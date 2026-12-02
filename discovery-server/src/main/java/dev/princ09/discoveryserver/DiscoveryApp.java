package dev.princ09.discoveryserver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
@SpringBootApplication @EnableEurekaServer
public class DiscoveryApp { public static void main(String[] a) { SpringApplication.run(DiscoveryApp.class, a); } }
