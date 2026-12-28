package com.ccyr.ciams.assets;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ccyr.ciams.assets.dto.AssetResponse;
import com.ccyr.ciams.assets.dto.CreateAssetRequest;
import com.ccyr.ciams.assets.dto.UpdateAssetRequest;
import com.ccyr.ciams.assets.mapper.AssetMapper;
import com.ccyr.ciams.department.Department;
import com.ccyr.ciams.department.DepartmentRepository;
import com.ccyr.ciams.product.Product;
import com.ccyr.ciams.product.ProductRepository;
import com.ccyr.ciams.utils.Functions.CollectionProcessors;
import com.ccyr.ciams.utils.exceptions.BusinessRuleException;
import com.ccyr.ciams.utils.exceptions.DuplicateResourceException;
import com.ccyr.ciams.utils.exceptions.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class AssetService {
    private final AssetRepository assetRepository;
    private final ProductRepository productRepository;
    private final DepartmentRepository departmentRepository;

    public AssetService(
        AssetRepository assetRepository, 
        ProductRepository productRepository, 
        DepartmentRepository departmentRepository) 
    {
        this.assetRepository = assetRepository;
        this.productRepository = productRepository;
        this.departmentRepository = departmentRepository;
    }

    public Slice<AssetResponse> getProductAssets(Long ProductId, Pageable pageable) {
        return assetRepository.findByProductId(ProductId, pageable)
                .map(i -> AssetMapper.assetToAssetResponse(i));
    }

    @Transactional
    public Set<AssetResponse> addAssetsToProduct(Long productId, List<CreateAssetRequest> assetsToAdd) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + productId + " not found."));

        if (assetsToAdd == null || assetsToAdd.isEmpty()) {
            // return Set.of();
            throw new BusinessRuleException("No asset was provided.");
        }

        List<String> normalizedSns = assetsToAdd.stream().map(i -> i.sn().trim().toLowerCase()).toList();
        Set<String> duplicatedSns = CollectionProcessors.findDuplicates(normalizedSns);

        if (duplicatedSns != null && !duplicatedSns.isEmpty()){
            throw new DuplicateResourceException("The following serial numbers are duplicated: ["+ String.join(", ", duplicatedSns)+"]");   
        }

        List<String> existingSns = assetRepository.findExistingSnsBySnInIgnoreCase(normalizedSns);

        if (existingSns != null && !existingSns.isEmpty()){
            throw new DuplicateResourceException("The following serial numbers are already registered in the system: [" + String.join(", ", existingSns) +"]");
        }

        Set<Long> departmentIds = assetsToAdd.stream().map(i -> i.departmentId()).collect(Collectors.toSet()); 
        Map<Long, Department> departmentMap = departmentRepository.findAllById(departmentIds)
            .stream().collect(Collectors.toMap(i -> i.getId(), i -> i));

        List<Asset> assets = assetsToAdd.stream().map(i -> {
            Department department = departmentMap.get(i.departmentId());
            if (department == null){
                throw new ResourceNotFoundException("Department with id: " + i.departmentId() + " not found.");
            }
            if (!department.isActive()){
                throw new BusinessRuleException("Department with id: " + i.departmentId() + " not active.");
            }
            i.sn().trim();
            return AssetMapper.createAssetRequestToAsset(product, i, department);
        }).toList();

        product.setAvailableQuantity(product.getAvailableQuantity() + 
           (int) assets.stream().filter(i -> i.getAssetStatus() == AssetStatus.AVAILABLE).count());
        assetRepository.saveAll(assets);

        return assets.stream().map(i -> AssetMapper.assetToAssetResponse(i)).collect(Collectors.toSet());
    }
    @Transactional 
    public Set<AssetResponse> updateMultipleAssets(HashMap<Long, UpdateAssetRequest> assetsToUpdate){
        Set<Long> assetIds = new HashSet<Long> (assetsToUpdate.keySet());
        Map<Long, Asset> assets = assetRepository.findAllById(assetIds).stream()
            .collect(Collectors.toMap(i -> i.getId(), i -> i));
        Set<Long> foundAssetIds = new HashSet<Long>(assets.keySet());

        if (assetIds.size() != foundAssetIds.size()){
            Set<String> notFoundDepartmentIds = foundAssetIds.stream()
                .filter(i -> !assetIds.contains(i))
                .map(i -> i.toString())
                .collect(Collectors.toSet());
            
            throw new ResourceNotFoundException("Assets with id: [" + String.join(", ",  notFoundDepartmentIds) +"]");
        }

        List<String> updatedAssetSns = assetsToUpdate.values().stream().map(i -> i.sn().trim().toLowerCase()).toList();
        Set<String> duplicatedSns = CollectionProcessors.findDuplicates(updatedAssetSns);
        
        if(duplicatedSns != null && !duplicatedSns.isEmpty()){
            throw new DuplicateResourceException("The following serial numbers are duplicated: ["+ String.join(", ", duplicatedSns) + "]");
        }

        Set<String> assetSns = assets.values().stream().map(i -> i.getSn().trim().toLowerCase()).collect(Collectors.toSet());
        Set<String> updatedSns = updatedAssetSns.stream()
            .filter(i -> !assetSns.contains(i)).collect(Collectors.toSet());

        List<String> existingSns = assetRepository.findExistingSnsBySnInIgnoreCase(updatedSns);

        if (existingSns != null && !existingSns.isEmpty()){
            throw new DuplicateResourceException("The following serial numbers are already registered in the system: [" + String.join(", ", existingSns) +"]");
        }

        Set<Long> productIds = assetsToUpdate.values().stream()
            .map(i -> i.productId()).collect(Collectors.toSet());
        Map<Long, Product> products = productRepository.findAllById(productIds).stream()
            .collect(Collectors.toMap(i -> i.getId(), i -> i));
        Set<Long> departmentIds = assetsToUpdate.values().stream()
            .map(i -> i.departmentId()).collect(Collectors.toSet());
        Map<Long, Department> departments = departmentRepository.findAllById(departmentIds).stream()
            .collect(Collectors.toMap(i -> i.getId(), i -> i));

        for(Map.Entry<Long, Asset> i : assets.entrySet()){
            Asset asset = i.getValue();
            Long assetId = i.getKey();
            UpdateAssetRequest updateAssetRequest = assetsToUpdate.get(assetId);

            Product product = products.get(updateAssetRequest.productId());
            Department department = departments.get(updateAssetRequest.departmentId());

            if(product == null){
                throw new ResourceNotFoundException("Product with id: "+ updateAssetRequest.productId() +" not found.");
            }
            if(!product.isActive()){
                throw new BusinessRuleException("Product with id: "+ updateAssetRequest.productId() +" not active.");
            }
            if(department == null){
                throw new ResourceNotFoundException("Department with id: "+ updateAssetRequest.departmentId() +" not found.");
            }
            if(!department.isActive()){
                throw new BusinessRuleException("Department with id: " + updateAssetRequest.departmentId() +" not active.");
            }

            asset.setProduct(product);
            asset.setSn(updateAssetRequest.sn().trim());
            asset.setAssetStatus(updateAssetRequest.assetStatus());
            asset.setDepartment(department);
        }
        
        return assetRepository.saveAll(assets.values()).stream()
            .map(i -> AssetMapper.assetToAssetResponse(i))
            .collect(Collectors.toSet());
         
    }

    // public AssetResponse updateSingleAsset(Long assetId, UpdateAssetService
    // updateRequest)

    // public Set<AssetResponse> updateMultipleAssets(HashMap<Long, UpdateRequest>
    // assetsToUpdate){} <AssetId, UpdateRequest>

}
