package tn.itbs.agri.donnees;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class DonneesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DonneesServiceApplication.class, args);
	}

}
