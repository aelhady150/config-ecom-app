package prep.ent.inventory_service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import prep.ent.inventory_service.entities.Product;

@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product, String>{

}
