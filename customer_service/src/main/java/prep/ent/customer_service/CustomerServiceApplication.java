package prep.ent.customer_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import prep.ent.customer_service.config.CustomerConfigParams;
import prep.ent.customer_service.entities.Customer;
import prep.ent.customer_service.repository.CustomerRepository;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);

	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
		return args -> {
			customerRepository.save(new Customer("Achraf", "achraf@gmail.com"));
			customerRepository.save(new Customer("Taha", "taha@gmail.com"));
			customerRepository.save(new Customer("Ahmed", "ahmed@gmail.com"));

			customerRepository.findAll().forEach(c->{
				System.out.println("************");
				System.out.println(c.getId());
				System.out.println(c.getNom());
				System.out.println(c.getMail());
				System.out.println("************");

			});
		};
	}
}
