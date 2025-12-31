package prep.ent.inventory_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import prep.ent.inventory_service.entities.Product;
import prep.ent.inventory_service.repositories.ProductRepository;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(ProductRepository productRepository){
		return args -> {

			productRepository.save(new Product(UUID.randomUUID().toString(), "Iphone 17", "15000", 5));
			productRepository.save(new Product(UUID.randomUUID().toString(), "Mac", "35000", 8));
			productRepository.save(new Product(UUID.randomUUID().toString(), "Imprimante", "5000", 15));


			productRepository.findAll().forEach(p->{
				System.out.println(p.toString());
			});

		};
	}

}
