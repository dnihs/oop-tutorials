# Testing Notes - Tutorial 8

1. **What Was Tested and Why:** DigitalProductTest verifies price validation and 0–20% discount boundaries (catching real bugs where Product.setPrice accepted negative prices and DigitalProduct.applyDiscount lacked both range validation and initial discountedPrice assignment), ProductServiceTest checks success and ProductNotFoundException failure paths for product CRUD operations, and InMemoryProductRepositoryTest verifies ID generation, missing-ID lookups, and deletion in the in-memory store, and ProductControllerTest verifies HTTP 200 and 404 responses via MockMvc.

2. **Why the Repository Is Mocked:** In ProductServiceTest, ProductRepository is replaced with a Mockito @Mock injected via @InjectMocks so the service layer is tested in complete isolation, meaning any failing test pinpoints a defect in ProductService's business logic rather than in InMemoryProductRepository's storage implementation.

3. **Coverage Results:** Running all tests with coverage in IntelliJ achieved 100% line coverage on ProductService and 100% on InMemoryProductRepository.