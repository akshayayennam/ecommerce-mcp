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

			Product p3 = new Product();
			p3.setId("P1003");
			p3.setSku("SKU1003");
			p3.setName("Mechanical Keyboard");
			p3.setDescription("RGB Mechanical Keyboard");
			p3.setPrice(new BigDecimal("2499"));
			p3.setStock(40);
			p3.setCategory("Accessories");
			p3.setImageUrl("keyboard.jpg");
			repository.save(p3);

			Product p4 = new Product();
			p4.setId("P1004");
			p4.setSku("SKU1004");
			p4.setName("Monitor");
			p4.setDescription("24 Inch Full HD Monitor");
			p4.setPrice(new BigDecimal("12000"));
			p4.setStock(20);
			p4.setCategory("Electronics");
			p4.setImageUrl("monitor.jpg");
			repository.save(p4);

			Product p5 = new Product();
			p5.setId("P1005");
			p5.setSku("SKU1005");
			p5.setName("USB Hub");
			p5.setDescription("4 Port USB Hub");
			p5.setPrice(new BigDecimal("799"));
			p5.setStock(60);
			p5.setCategory("Accessories");
			p5.setImageUrl("hub.jpg");
			repository.save(p5);

			Product p6 = new Product();
			p6.setId("P1006");
			p6.setSku("SKU1006");
			p6.setName("Webcam");
			p6.setDescription("HD Webcam");
			p6.setPrice(new BigDecimal("2999"));
			p6.setStock(25);
			p6.setCategory("Electronics");
			p6.setImageUrl("webcam.jpg");
			repository.save(p6);

			Product p7 = new Product();
			p7.setId("P1007");
			p7.setSku("SKU1007");
			p7.setName("Bluetooth Speaker");
			p7.setDescription("Portable Speaker");
			p7.setPrice(new BigDecimal("1999"));
			p7.setStock(35);
			p7.setCategory("Audio");
			p7.setImageUrl("speaker.jpg");
			repository.save(p7);

			Product p8 = new Product();
			p8.setId("P1008");
			p8.setSku("SKU1008");
			p8.setName("Smart Watch");
			p8.setDescription("Fitness Smart Watch");
			p8.setPrice(new BigDecimal("4999"));
			p8.setStock(30);
			p8.setCategory("Wearables");
			p8.setImageUrl("watch.jpg");
			repository.save(p8);

			Product p9 = new Product();
			p9.setId("P1009");
			p9.setSku("SKU1009");
			p9.setName("External SSD");
			p9.setDescription("1TB SSD");
			p9.setPrice(new BigDecimal("6999"));
			p9.setStock(18);
			p9.setCategory("Storage");
			p9.setImageUrl("ssd.jpg");
			repository.save(p9);

			Product p10 = new Product();
			p10.setId("P1010");
			p10.setSku("SKU1010");
			p10.setName("Gaming Headset");
			p10.setDescription("Noise Cancelling Headset");
			p10.setPrice(new BigDecimal("3499"));
			p10.setStock(22);
			p10.setCategory("Audio");
			p10.setImageUrl("headset.jpg");
			repository.save(p10);
		};
	}
}