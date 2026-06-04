package com.ecommerce.mcp.config;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ecommerce.mcp.entity.Product;
import com.ecommerce.mcp.repository.ProductRepository;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner loadData(ProductRepository repository) {

		return args -> {

			Product p1 = new Product();

			p1.setId("P1001");
			p1.setSku("SKU1001");
			p1.setName("Gaming Laptop");
			p1.setDescription("16GB RAM Gaming Laptop");
			p1.setPrice(new BigDecimal("75000"));
			p1.setStock(15);
			p1.setCategory("Electronics");
			p1.setImageUrl("laptop.jpg");

			repository.save(p1);

			Product p2 = new Product();

			p2.setId("P1002");
			p2.setSku("SKU1002");
			p2.setName("Wireless Mouse");
			p2.setDescription("Bluetooth Mouse");
			p2.setPrice(new BigDecimal("999"));
			p2.setStock(50);
			p2.setCategory("Accessories");
			p2.setImageUrl("mouse.jpg");

			repository.save(p2);
		};
	}
}