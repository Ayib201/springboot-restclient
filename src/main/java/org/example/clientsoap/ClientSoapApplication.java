package org.example.clientsoap;

import org.example.clientsoap.generated.ProductDTO;
import org.example.clientsoap.generated.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClientSoapApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientSoapApplication.class, args);
    }


   /* @Bean
    CommandLineRunner test(ProductService productService){
        return args -> {
            ProductDTO productDTO = new ProductDTO();
            productDTO.setNom("Portable");
            productDTO.setPrix(2000.0);
            productDTO.setQuantite(10);

            productService.createProduct(productDTO);

            productService.getAllProducts().forEach(
                    System.out::println
            );

            productService.deleteProduct(5L);
        };
    }*/
}
