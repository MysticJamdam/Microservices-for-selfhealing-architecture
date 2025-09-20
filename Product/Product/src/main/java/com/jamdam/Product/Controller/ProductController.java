package com.jamdam.Product.Controller;

import com.jamdam.Product.Services.ProductService;
import com.jamdam.Product.dto.ProductResponse;
import com.jamdam.Product.dto.ProductRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getallproducts(){
        return new ResponseEntity<List<ProductResponse>>(productService.getproducts(), HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getproductbyId(@PathVariable String id){
        return productService.getproductbyid(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createproduct(@RequestBody ProductRequest productRequest){
        return new ResponseEntity<ProductResponse>(productService.addproduct(productRequest),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Integer id, @RequestBody ProductRequest productRequest){
        return new ResponseEntity<ProductResponse>(productService.reviseProduct(id, productRequest) , HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteproduct(@PathVariable Integer id){
        boolean isdeleted = productService.deleteprod(id);
        return isdeleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchproduct(@RequestParam String keyword){
        return new ResponseEntity<List<ProductResponse>>(productService.searchproducts(keyword), HttpStatus.FOUND);
    }
}
