package com.example.demo.Controller;

import com.example.demo.Entity.Product;
import com.example.demo.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class ProductEntryController {

    @Autowired
    ProductRepository repo;

    // post image in mysql
    @PostMapping("/add-image-db")
    public String add(@ModelAttribute Product product,
                      @RequestPart("image1") MultipartFile file) throws IOException {
        product.setImage(file.getBytes());
        product.setImageType(file.getContentType());
        repo.save(product);
        return "redirect:/productpage";
    }
}
