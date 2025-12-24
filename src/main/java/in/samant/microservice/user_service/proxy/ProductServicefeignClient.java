package in.samant.microservice.user_service.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import in.samant.microservice.user_service.productclient.dto.ProductDto;

//@FeignClient(name="product-service")
//@FeignClient(name = "apigateway-service")
@FeignClient(name = "apigateway-service",fallbackFactory = ProductServicefeignClientFallback.class )
public interface ProductServicefeignClient {

    @GetMapping("/product-service/products/{id}")
    ProductDto getProductById(@PathVariable("id") Long id);
}

