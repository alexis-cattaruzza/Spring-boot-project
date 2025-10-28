package be.vinci.ipl.projet2024.group08.mockauthentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MockAuthenticationApplication {

  public static void main(String[] args) {
    SpringApplication.run(MockAuthenticationApplication.class, args);
  }

}
