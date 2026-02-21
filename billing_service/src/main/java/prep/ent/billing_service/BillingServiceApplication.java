package prep.ent.billing_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import prep.ent.billing_service.entities.Bill;
import prep.ent.billing_service.entities.ProductItem;
import prep.ent.billing_service.feign.CustomerRestClient;
import prep.ent.billing_service.feign.ProductRestClient;
import prep.ent.billing_service.modele.Customer;
import prep.ent.billing_service.modele.Product;
import prep.ent.billing_service.repositories.BillRepository;
import prep.ent.billing_service.repositories.ProductItemRepository;

import java.util.Collection;
import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(BillRepository billRepository,
										ProductItemRepository productItemRepository,
										CustomerRestClient customerRestClient,
										ProductRestClient productRestClient){

		return args -> {
			Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
			Collection<Product> products = productRestClient.getAllProducts().getContent();

			System.out.println(customers.toString());
			System.out.println(products.toString());

			customers.forEach(c -> {

				Bill bill = Bill.builder()
						.billingDate(new Date())
						.customerId(c.getId())
						.build();
				billRepository.save(bill);

				products.forEach(p->{
					ProductItem productItem = ProductItem.builder()
							.bill(bill)
							.productId(p.getId())
							.quantity(1+new Random().nextInt(10))
							.unitPrice(p.getPrice())
							.build();
					productItemRepository.save(productItem);
				});
			});
		};
	}
}
