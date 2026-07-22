package org.example.clientsoap.Controller;


import org.example.clientsoap.generated.ProductDTO;
import org.example.clientsoap.generated.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {


    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductDTO> getAll(){
        return productService.getAllProducts();
    }


}
