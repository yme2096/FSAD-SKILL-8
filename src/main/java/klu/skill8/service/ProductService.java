package klu.skill8.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.skill8.model.Product;
import klu.skill8.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product addProduct(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }

    public List<Product> getByCategory(String category){
        return repo.findByCategory(category);
    }

    public List<Product> filterPrice(double min,double max){
        return repo.findByPriceBetween(min,max);
    }

    public List<Product> sortProducts(){
        return repo.sortByPrice();
    }

    public List<Product> expensive(double price){
        return repo.expensiveProducts(price);
    }
}