package prep.ent.billing_service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import prep.ent.billing_service.entities.ProductItem;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
