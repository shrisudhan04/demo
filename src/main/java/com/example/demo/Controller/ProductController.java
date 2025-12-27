package com.example.demo.Controller;

import org.springframework.core.io.Resource;
import com.example.demo.Entity.Product;
import com.example.demo.Repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@CrossOrigin("*")

@RestController
public class ProductController {

    @Autowired
    ProductRepository repo;

    String uploadDirectory=System.getProperty("user.dir")+"/src/main/webApp/images";

    //add from post man
    @PostMapping("/addproduct")
    public ResponseEntity<Product> addproduct(@RequestBody Product product){
        return new ResponseEntity<>(repo.save(product), HttpStatus.CREATED);
    }

    //display in the table
    @GetMapping("/display-product")
   public ResponseEntity<List<Product>> display(){
    return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
    }

    //diplsya by id
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getbyid(@PathVariable long id){
        return new ResponseEntity<>(repo.findById(id).get(), HttpStatus.OK);
    }

    //posting with images
    @PostMapping("/addproduct-image")
    public Product saveImage(@ModelAttribute Product product,
                             @RequestPart ("image") MultipartFile file) throws IOException {
        String name=file.getOriginalFilename();
        Path filenameandpath= Paths.get(uploadDirectory,name);
        Files.write(filenameandpath,file.getBytes());
        product.setProfileimage(name);
        return repo.save(product);
    }

    //DISPLAY IMAGE
    @GetMapping("/display-image/{id}")
    public ResponseEntity<Resource> getiage(@PathVariable long id) throws IOException {
        Optional<Product> product= repo.findById(id);
        Path imagepath=Paths.get(uploadDirectory,product.get().getProfileimage());
        Resource resource =new FileSystemResource(imagepath.toFile());
        String contentType=Files.probeContentType(imagepath);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
    }

    //display image fomr db
    @GetMapping("/display-image-db/{id}")
    public ResponseEntity<byte[]> display(@PathVariable long id){
    Product product=repo.findById(id).orElseThrow();
    return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(product.getImageType()))
            .body(product.getImage());
    }
}
