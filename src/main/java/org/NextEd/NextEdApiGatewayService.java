package org.NextEd;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class NextEdApiGatewayService {
    public static void main(String[] args) {
        SpringApplication.run(NextEdApiGatewayService.class, args);
    }
}