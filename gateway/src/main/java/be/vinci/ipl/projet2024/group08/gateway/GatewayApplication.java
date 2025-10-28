package be.vinci.ipl.projet2024.group08.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "be.vinci.ipl.projet2024.group08.Proxy",
        "be.vinci.ipl.projet2024.group08.gateway"
})
@EnableFeignClients(basePackages = "be.vinci.ipl.projet2024.group08.Proxy")
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}