package dev.princ09.orderservice;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
@SpringBootApplication
public class OrderApp {
  public static void main(String[] a) { SpringApplication.run(OrderApp.class, a); }
  /** @LoadBalanced resolves "http://inventory-service" through Eureka discovery. */
  @Bean @LoadBalanced RestTemplate restTemplate() { return new RestTemplate(); }
}
