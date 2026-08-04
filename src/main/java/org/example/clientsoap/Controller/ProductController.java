package org.example.clientsoap.Controller;


import org.example.clientsoap.dto.ProductDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {


    private final RestClient restClient;

    public ProductController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping
    public List<ProductDTO> getAll(){
        return restClient.get()
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductDTO>>() {});
    }

    @GetMapping("/{id}")
    public ProductDTO getOne(@PathVariable Long id){
        return restClient.get()
                .uri("/{id}", id)
                .retrieve()
                .body(ProductDTO.class);
    }

    @PostMapping
    public ProductDTO create(@RequestBody ProductDTO product){
        return restClient.post()
                .body(product)
                .retrieve()
                .body(ProductDTO.class);
    }

    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable Long id, @RequestBody ProductDTO product){
        return restClient.put()
                .uri("/{id}", id)
                .body(product)
                .retrieve()
                .body(ProductDTO.class);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        restClient.delete()
                .uri("/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }

}
