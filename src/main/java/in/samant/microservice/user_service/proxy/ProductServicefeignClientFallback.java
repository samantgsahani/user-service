package in.samant.microservice.user_service.proxy;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import in.samant.microservice.user_service.productclient.dto.ProductDto;

@Component
public class ProductServicefeignClientFallback implements FallbackFactory<ProductServicefeignClient> {

	@Override
	public ProductServicefeignClient create(Throwable cause) {
 
		return new ProductServicefeignClient() {
			
			@Override
			public ProductDto getProductById(Long id) {
				// TODO Auto-generated method stub
				return null;
			}
		};
		
	}

}
