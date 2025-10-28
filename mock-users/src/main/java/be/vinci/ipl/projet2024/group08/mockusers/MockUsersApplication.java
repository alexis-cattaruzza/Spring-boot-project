package be.vinci.ipl.projet2024.group08.mockusers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class MockUsersApplication {

	public static void main(String[] args) {
		SpringApplication.run(MockUsersApplication.class, args);
	}

}
