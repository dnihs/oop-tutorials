package uk.ac.westminster.products_api.model;

public abstract class Product {
    private Long id;
    private String name;
    private double price;

    public Product() {

    }

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

//    When this method is commented out, Jackson cannot see the field,
    //    and it silently skips over it. This can be identified with API testing using Postman or Swagger UI.

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public abstract String getSummary();
}
