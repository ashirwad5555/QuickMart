package com.ashirwad.ecom.Service;

import com.ashirwad.ecom.Model.Product;
import com.ashirwad.ecom.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo ;
    public List<Product> getAllProducts() {
        List<Product> products = repo.findAll();
        System.out.println("Products fetched: " + products);
        return products;
    }

    public Product getProductById(int id) {
        return repo.findById(id).get();
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);

    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        Product product2 = repo.findById(id).get();

        // Update all fields
        product2.setName(product.getName());
        product2.setBrand(product.getBrand());
        product2.setDescription(product.getDescription());
        product2.setPrice(product.getPrice());
        product2.setCategory(product.getCategory());
        product2.setReleaseDate(product.getReleaseDate());
        product2.setAvailable(product.isAvailable());
        product2.setQuantity(product.getQuantity());

        // Update image fields
        if (imageFile != null && !imageFile.isEmpty()) {
            product2.setImageName(imageFile.getOriginalFilename());
            product2.setImageType(imageFile.getContentType());
            product2.setImageData(imageFile.getBytes());
        }

        return repo.save(product2);
    }

    public void deleteProduct(int id) {

        repo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}
