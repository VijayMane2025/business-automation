
package com.business.business.automation.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.business.business.automation.dto.ProductRequest;
import com.business.business.automation.dto.ProductResponse;
import com.business.business.automation.entity.Product;
import com.business.business.automation.entity.Seller;
import com.business.business.automation.repository.ProductRepository;
import com.business.business.automation.repository.SellerRepository;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;

    public ProductServiceImpl(
            ProductRepository productRepository,
            SellerRepository sellerRepository) {

        this.productRepository = productRepository;
        this.sellerRepository = sellerRepository;
    }

    @Override
    public ProductResponse addProduct(ProductRequest request) {

        Seller seller = getSeller(request.getSellerId());

        validateProduct(request);

        Product product = new Product();

        product.setSeller(seller);
        product.setProductName(request.getProductName());
        product.setProductLink(request.getProductLink());
        product.setProductImage(request.getProductImage());
        product.setListedPrice(request.getListedPrice());
        product.setOfferPrice(request.getOfferPrice());

        if (request.getStatus() != null) {
            product.setStatus(request.getStatus());
        }

        Product savedProduct = productRepository.save(product);

        return convertToResponse(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {

        Product product = getProduct(id);

        return convertToResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsBySeller(Long sellerId) {

        getSeller(sellerId);

        return productRepository.findBySeller_Id(sellerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public ProductResponse updateProduct(
            Long id, ProductRequest request) {

        Product product = getProduct(id);

        Seller seller = getSeller(request.getSellerId());

        validateProduct(request);

        product.setSeller(seller);
        product.setProductName(request.getProductName());
        product.setProductLink(request.getProductLink());
        product.setProductImage(request.getProductImage());
        product.setListedPrice(request.getListedPrice());
        product.setOfferPrice(request.getOfferPrice());

        if (request.getStatus() != null) {
            product.setStatus(request.getStatus());
        }

        Product updatedProduct = productRepository.save(product);

        return convertToResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {

        Product product = getProduct(id);

        productRepository.delete(product);
    }

    private Product getProduct(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with ID: " + id));
    }

    private Seller getSeller(Long sellerId) {

        if (sellerId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Seller ID is required");
        }

        return sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Seller not found with ID: " + sellerId));
    }

    private void validateProduct(ProductRequest request) {

        if (request.getProductName() == null
                || request.getProductName().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Product name is required");
        }

        if (request.getListedPrice() != null
                && request.getListedPrice().signum() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Listed price cannot be negative");
        }

        if (request.getOfferPrice() != null
                && request.getOfferPrice().signum() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Offer price cannot be negative");
        }

        if (request.getOfferPrice() != null
                && request.getListedPrice() != null
                && request.getOfferPrice()
                        .compareTo(request.getListedPrice()) > 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Offer price cannot exceed listed price");
        }

        if (request.getStatus() != null
                && !List.of("ACTIVE", "INACTIVE")
                        .contains(request.getStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid product status");
        }
    }

    private ProductResponse convertToResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getSeller().getId(),
                product.getProductName(),
                product.getProductLink(),
                product.getProductImage(),
                product.getListedPrice(),
                product.getOfferPrice(),
                product.getStatus(),
                product.getCreatedAt()
        );
    }
}
