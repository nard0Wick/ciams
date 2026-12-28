package com.ccyr.ciams.assets.mapper;

import com.ccyr.ciams.assets.Asset;
import com.ccyr.ciams.assets.dto.AssetResponse;
import com.ccyr.ciams.assets.dto.CreateAssetRequest;
import com.ccyr.ciams.assets.dto.AssetResponse.LocationDetails;
import com.ccyr.ciams.department.Department;
import com.ccyr.ciams.product.Product;

public class AssetMapper {

    public static Asset createAssetRequestToAsset(
            Product product,
            CreateAssetRequest request,
            Department department) {
        return new Asset(product, request.sn(), request.assetStatus(), department);
    }

    public static AssetResponse assetToAssetResponse(
        Asset asset
    ){
        return new AssetResponse(
            asset.getId(), 
            asset.getSn(), 
            asset.getAssetStatus(), 
            new LocationDetails(
                asset.getDepartment().getBuilding().getId(), 
                asset.getDepartment().getBuilding().getName(), 
                asset.getDepartment().getId(), 
                asset.get    // public static Asset updateAssetRequestToAsset(
    //     Product product,
    //     UpdateAssetRequest updatedAsset,
    //     Department department
    // ){
    //     return new Asset(product, updatedAsset.sn(), updatedAsset.assetStatus(), department);
    // }

    // public static List<Asset>
    // createProductRequestToAssetList(CreateProductRequest createProductRequest,
    // Product product) {
    // return createProductRequest.assets().stream()
    // .map(i -> new Asset(product, i.sn(), i.assetStatus(),
    // departmentRepository.findById(i.departmentId()).orElseThrow(() -> new
    // ResourceNotFoundException("Departmet id :" + i.departmenId() + " not
    // found.")))).toList();

    // // return createProductRequest.assets().stream()
    // // .map(i -> new Asset(product, i.sn(), i.assetStatus(),
    // departmentRepository.findById(i.departmentId()).orElseThrow(() ->)))

    // }
}
