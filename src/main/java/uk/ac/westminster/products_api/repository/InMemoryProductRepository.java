package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.*;


@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new DigitalProduct(
                null,
                "Java For Dummies",
                59.99,
                "/resources/ebooks/java_for_dummies.pdf",
                12
        ));
        save(new PhysicalProduct(
                null,
                "Sony Headphones",
                99.99,
                0.7,
                "9x4x3"
        ));
    }


    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}

