package uk.ac.westminster.products_api.model;

public class Customer {
    private Long id;
    private String name;
    private String email;
    private Address address;
    private static int customerCount = 0;
    private String[] tags;

    public Customer(){
        customerCount++;

    }

    public Customer(Long id, String name, String email, Address address){
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        customerCount++;
    }
    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public Address getAddress(){
        return address;
    }
    public static int getCustomerCount(){
        return customerCount;
    }

    public String[] getTags(){
        return tags;
    }
    public void setTags(String[] tags){
        this.tags = tags;
    }
}
