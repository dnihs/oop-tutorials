package uk.ac.westminster.products_api.service;

import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public ProductService() {
        products.add(new DigitalProduct(
                nextId++, "Java For Dummies", 59.99,
                "/resources/ebooks/java_for_dummies.pdf", 12
        ));
        products.add(new PhysicalProduct(
                nextId++, "Sony Headphones", 99.99, 0.7, "9x4x3"
        ));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public Product addProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id) {
        getProductById(id);
        products.removeIf(product -> product.getId().equals(id));
    }

    public List<Product> findByName(String name) {
        return products.stream()
                .filter(product -> product.getName().contains(name))
                .toList();
    }

    public List<Product> findCheaperThan(double price) {
        return products.stream()
                .filter(product -> product.getPrice() < price)
                .toList();
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();


        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

}
