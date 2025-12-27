package com.example.demo.Pagnation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ProductPagnation {

    @GetMapping("/productpage")
    public String product(){
        return "productentry";
    }

    @GetMapping("/display-products")
    public String displayprducts(){
        return "displayProducts";
    }
}
