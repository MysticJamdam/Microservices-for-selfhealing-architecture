package com.jamdam.Product.Services;

import com.jamdam.Product.Repository.ResourceNotFound;
import com.jamdam.Product.dto.ProductRequest;
import com.jamdam.Product.dto.ProductResponse;
import com.jamdam.Product.Repository.ProductRepository;
import com.jamdam.Product.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductRepository productRepository;

    public ProductResponse addproduct(ProductRequest productRequest) {
        Product product = new Product();
        ProductRequestToProduct(productRequest, product);
        Product savedProduct = productRepository.save(product);
        return ProductToProductResponse(savedProduct);
    }

    public ProductResponse ProductToProductResponse(Product savedProduct) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(savedProduct.getId());
        productResponse.setName(savedProduct.getName());
        productResponse.setImageurl(savedProduct.getImageurl());
        productResponse.setDescription(savedProduct.getDescription());
        productResponse.setCategory(savedProduct.getCategory());
        productResponse.setPrice(savedProduct.getPrice());
        productResponse.setQuantity(savedProduct.getQuantity());
        productResponse.setActive(savedProduct.getActive());
        return productResponse;
    }

    public void ProductRequestToProduct(ProductRequest productRequest, Product product) {
        product.setCategory(productRequest.getCategory());
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setImageurl(productRequest.getImageurl());
        product.setQuantity(productRequest.getQuantity());
    }

    public ProductResponse reviseProduct(Integer id, ProductRequest productRequest) {
        Product existingproduct = productRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Product with ID " + id + " not found!"));
        ProductRequestToProduct(productRequest, existingproduct);
        Product savedproduct = productRepository.save(existingproduct);
        return ProductToProductResponse(savedproduct);
    }

    public List<ProductResponse> getproducts() {
        List<Product> allentries = productRepository.findByActiveTrue();
        List<ProductResponse> allproducts = new ArrayList<>();
        for (Product product : allentries){
            ProductResponse productResponse = ProductToProductResponse(product);
            allproducts.add(productResponse);
        }
        return allproducts;

    }

    public boolean deleteprod(Integer id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Id: " + id + " not found inside product database"));
        boolean deleted;
        if(product != null){
            product.setActive(false);
            productRepository.save(product);
            deleted = true;
        }
        else{
            deleted = false;
        }
        return deleted;

    }

    public List<ProductResponse> searchproducts(String keyword) {
        return productRepository.searchproduct(keyword).stream()
                .map(this::ProductToProductResponse)
                .collect(Collectors.toList());
    }

    public Optional<ProductResponse> getproductbyid(String id) {
        return productRepository.findByIdAndActiveTrue(Integer.valueOf(id)).map(this::ProductToProductResponse);
    }
}
