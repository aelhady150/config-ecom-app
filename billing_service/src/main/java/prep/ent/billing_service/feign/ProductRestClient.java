package prep.ent.billing_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import prep.ent.billing_service.modele.Product;

@FeignClient(name="inventory_service")
public interface ProductRestClient {

    @GetMapping(name="/products/{id}")
    Product getProductById(@PathVariable String id);
}
