package com.ccyr.ciams.product;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ccyr.ciams.assets.Asset;
import com.ccyr.ciams.assets.AssetRepository;
import com.ccyr.ciams.assets.AssetStatus;
import com.ccyr.ciams.assets.mapper.AssetMapper;
import com.ccyr.ciams.department.Department;
import com.ccyr.ciams.department.DepartmentRepository;
import com.ccyr.ciams.product.dtos.CreateProductRequest;
import com.ccyr.ciams.product.dtos.ProductResponse;
import com.ccyr.ciams.product.dtos.UpdateProductRequest;
import com.ccyr.ciams.product.mapper.ProductMapper;
import com.ccyr.ciams.utils.Functions.CollectionProcessors;
import com.ccyr.ciams.utils.exceptions.BusinessRuleException;
import com.ccyr.ciams.utils.exceptions.DuplicateResourceException;
import com.ccyr.ciams.utils.exceptions.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository productRepository;
    private final DepartmentRepository departmentRepository;
    private final AssetRepository assetRepository;

    public ProductService(
            ProductRepository productRepository,
            DepartmentRepository departmentRepository,
            AssetRepository assetRepository) {
        this.productRepository = productRepository;
        this.departmentRepository = departmentRepository;
        this.assetRepository = assetRepository;
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id + " not found."));

        return ProductMapper.productToProductResponse(product);
    }

    @Transactional
    public ProductResponse createProduct(CreateProductRequest request) {
        if (productRepository.existsByModelIgnoreCase(request.model())) {
            throw new DuplicateResourceException(
                    "Product with model " + request.model() + " already exists in the catalog. " +
                            "Please add new assets to the existing product instead.");
        }

        Product product = ProductMapper.createProductRequestToProduct(request);

        if (request.assets() == null || request.assets().isEmpty()) {
            product.setAvailableQuantity(0);
            return ProductMapper.productToProductResponse(productRepository.save(product));
        }

        Set<Long> departmentIds = request.assets().stream()
                .map(i -> i.departmentId()).collect(Collectors.toSet());

        Map<Long, Department> departmentMap = departmentRepository.findAllById(departmentIds).stream()
                .collect(Collectors.toMap(i -> i.getId(), i -> i));
        
        List<String> normalizedSns = request.assets().stream().map(i -> i.sn().trim().toLowerCase()).toList();

        Set<String> duplicatedSns = CollectionProcessors.findDuplicates(normalizedSns);

        if (duplicatedSns != null && !duplicatedSns.isEmpty()){
            throw new DuplicateResourceException("The following serial numbers are duplicated: ["+ String.join(", ", duplicatedSns) +"]");
        }

        List<String> existingSns = assetRepository.findExistingSnsBySnInIgnoreCase(normalizedSns);

        if(existingSns != null && !existingSns.isEmpty()){
            throw new DuplicateResourceException("The following serial numbers are already registered in the system: ["+ String.join(",", existingSns) +"]");
        }
        
        List<Asset> assets = request.assets().stream().map(i -> {
            Department department = departmentMap.get(i.departmentId());
            if (department == null) {
                throw new ResourceNotFoundException("Department with id: " + i.departmentId() + " not found.");
            }
            if (!department.isActive()) {
                throw new BusinessRuleException("Department with id: " + i.departmentId() + " not active.");
            }
            i.sn().trim();
            return AssetMapper.createAssetRequestToAsset(product, i, department);
        }).toList();

        product.setAvailableQuantity(
                (int) assets.stream().filter(i -> i.getAssetStatus() == AssetStatus.AVAILABLE).count());

        Product savedProduct = productRepository.save(product);
        assetRepository.saveAll(assets);

        return ProductMapper.productToProductResponse(savedProduct);
    }

    @Transactional
    public ProductResponse updateProduct(UpdateProductRequest updateRequest, Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id + " not found."));

        product.setName(updateRequest.name());
        product.setDescription(updateRequest.description());

        if (!product.getModel().equalsIgnoreCase(updateRequest.model().trim())) {
            if (productRepository.existsByModelIgnoreCase(updateRequest.model().trim())) {
                throw new DuplicateResourceException(
                        "Product with model " + updateRequest.model() + " already exists.");
            }
            product.setModel(updateRequest.model().trim());
        }

        return ProductMapper.productToProductResponse(product);
    }

    @Transactional
    public ProductResponse toggleProductActiveness(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id + " not found."));

        product.setActive(!product.isActive());

        if (product.isActive()) {
            int affectedRows = assetRepository.updateProductAssetStatus(product.getId(), AssetStatus.DEPRECATED,
                    AssetStatus.AVAILABLE);
            product.setAvailableQuantity(affectedRows);
        } else {
            assetRepository.updateProductAssetStatus(product.getId(), AssetStatus.AVAILABLE, AssetStatus.DEPRECATED);
            product.setAvailableQuantity(0);
        }

        return ProductMapper.productToProductResponse(product);

    }

    public Page<ProductResponse> searchProduct(String search, Boolean isActive, Pageable pageable) {
        return productRepository.searchProducts(search, isActive, pageable)
                .map(p -> ProductMapper.productToProductResponse(p));
    }

}
