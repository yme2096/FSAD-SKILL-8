package klu.skill8.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.skill8.model.Product;
import klu.skill8.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping
    public Product addProduct(@RequestBody Product p){
        return service.addProduct(p);
    }

    @GetMapping
    public List<Product> getAll(){
        return service.getAll();
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category){
        return service.getByCategory(category);
    }

    @GetMapping("/filter")
    public List<Product> filterPrice(@RequestParam double min,@RequestParam double max){
        return service.filterPrice(min,max);
    }

    @GetMapping("/sorted")
    public List<Product> sort(){
        return service.sortProducts();
    }

    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price){
        return service.expensive(price);
    }
}