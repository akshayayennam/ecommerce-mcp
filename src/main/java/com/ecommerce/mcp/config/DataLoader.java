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
			
			Product p11 = new Product();
			p11.setId("P1011");
			p11.setSku("SKU1011");
			p11.setName("External SSD");
			p11.setDescription("1TB Portable SSD");
			p11.setPrice(new BigDecimal("4999"));
			p11.setStock(25);
			p11.setCategory("Storage");
			p11.setImageUrl("ssd.jpg");
			repository.save(p11);

			Product p12 = new Product();
			p12.setId("P1012");
			p12.setSku("SKU1012");
			p12.setName("Webcam");
			p12.setDescription("HD Webcam");
			p12.setPrice(new BigDecimal("1999"));
			p12.setStock(30);
			p12.setCategory("Accessories");
			p12.setImageUrl("webcam.jpg");
			repository.save(p12);

			Product p13 = new Product();
			p13.setId("P1013");
			p13.setSku("SKU1013");
			p13.setName("Gaming Chair");
			p13.setDescription("Ergonomic Chair");
			p13.setPrice(new BigDecimal("8999"));
			p13.setStock(12);
			p13.setCategory("Furniture");
			p13.setImageUrl("chair.jpg");
			repository.save(p13);

			Product p14 = new Product();
			p14.setId("P1014");
			p14.setSku("SKU1014");
			p14.setName("Printer");
			p14.setDescription("All-in-One Printer");
			p14.setPrice(new BigDecimal("6499"));
			p14.setStock(10);
			p14.setCategory("Office");
			p14.setImageUrl("printer.jpg");
			repository.save(p14);

			Product p15 = new Product();
			p15.setId("P1015");
			p15.setSku("SKU1015");
			p15.setName("Router");
			p15.setDescription("WiFi 6 Router");
			p15.setPrice(new BigDecimal("3499"));
			p15.setStock(22);
			p15.setCategory("Networking");
			p15.setImageUrl("router.jpg");
			repository.save(p15);

			Product p16 = new Product();
			p16.setId("P1016");
			p16.setSku("SKU1016");
			p16.setName("Tablet");
			p16.setDescription("10-inch Android Tablet");
			p16.setPrice(new BigDecimal("15999"));
			p16.setStock(18);
			p16.setCategory("Electronics");
			p16.setImageUrl("tablet.jpg");
			repository.save(p16);

			Product p17 = new Product();
			p17.setId("P1017");
			p17.setSku("SKU1017");
			p17.setName("Power Bank");
			p17.setDescription("20000mAh Power Bank");
			p17.setPrice(new BigDecimal("1499"));
			p17.setStock(50);
			p17.setCategory("Accessories");
			p17.setImageUrl("powerbank.jpg");
			repository.save(p17);

			Product p18 = new Product();
			p18.setId("P1018");
			p18.setSku("SKU1018");
			p18.setName("Smart Watch");
			p18.setDescription("Fitness Smart Watch");
			p18.setPrice(new BigDecimal("5999"));
			p18.setStock(28);
			p18.setCategory("Wearables");
			p18.setImageUrl("watch.jpg");
			repository.save(p18);

			Product p19 = new Product();
			p19.setId("P1019");
			p19.setSku("SKU1019");
			p19.setName("Bluetooth Speaker");
			p19.setDescription("Portable Speaker");
			p19.setPrice(new BigDecimal("2499"));
			p19.setStock(35);
			p19.setCategory("Audio");
			p19.setImageUrl("speaker.jpg");
			repository.save(p19);

			Product p20 = new Product();
			p20.setId("P1020");
			p20.setSku("SKU1020");
			p20.setName("Microphone");
			p20.setDescription("USB Microphone");
			p20.setPrice(new BigDecimal("2999"));
			p20.setStock(15);
			p20.setCategory("Audio");
			p20.setImageUrl("mic.jpg");
			repository.save(p20);
		};
	}
}