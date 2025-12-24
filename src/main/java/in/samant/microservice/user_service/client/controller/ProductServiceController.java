package in.samant.microservice.user_service.client.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.samant.microservice.user_service.productclient.dto.ProductDto;
import in.samant.microservice.user_service.proxy.ProductServicefeignClient;

@RestController
@RequestMapping("/user/products")
public class ProductServiceController {
    
    @Autowired
    private ProductServicefeignClient productClient;
    
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        ProductDto product = productClient.getProductById(id);
        return ResponseEntity.ok(product);
    }
}

