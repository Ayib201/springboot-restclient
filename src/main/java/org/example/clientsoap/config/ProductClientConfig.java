package org.example.clientsoap.config;


import org.example.clientsoap.generated.ProductService;
import org.example.clientsoap.generated.ProductServiceImplService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.example.clientsoap.*;
@Configuration
public class ProductClientConfig {

    @Bean
    public ProductService productService(){
        System.out.println("service ....");
        ProductServiceImplService factory = new ProductServiceImplService();
        return factory.getProductServiceImplPort();
    }
}
