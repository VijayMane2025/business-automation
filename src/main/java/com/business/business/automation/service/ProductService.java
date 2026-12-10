
package com.business.business.automation.service;

import java.util.List;
import com.business.business.automation.dto.ProductRequest;
import com.business.business.automation.dto.ProductResponse;

public interface ProductService {

    ProductResponse addProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    List<ProductResponse> getProductsBySeller(Long sellerId);

    ProductResponse updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);
}
