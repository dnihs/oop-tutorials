# Design Notes - Tutorial 7 



1. **Modularity:** By applying the Dependency Inversion Principle in ProductService, the service depends only on the ProductRepository interface and not directly on concrete InMemoryProductRepository class, separating business logic from storage details.

   

2. **Testability:** Because ProductController and ProductService now use constructor injection with private final fields instead of using @Autowired field injection, a unit test can instantiate new ProductService(fakeRepo) directly with a fake or mocked ProductRepository without starting the Spring application context, which was impossible before.

   

3. **The Swap Test:** Moving from in-memory storage to a real database would only require adding a new @Repository class that implements ProductRepository (such as DatabaseProductRepository) and removing InMemoryProductRepository while ProductService and ProductController will require zero lines of code changes.