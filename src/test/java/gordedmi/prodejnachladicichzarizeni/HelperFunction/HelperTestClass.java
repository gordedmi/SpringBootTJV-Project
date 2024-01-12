package gordedmi.prodejnachladicichzarizeni.HelperFunction;

import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import gordedmi.prodejnachladicichzarizeni.Enums.OrderStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class HelperTestClass {

    public static Customer createTestCustomer() {
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setFirstName("John");
        customer.setLastName("Doe");
        customer.setAddress("123 Main St");
        customer.setEmail("john.doe@example.com");
        customer.setPhoneNumber("555-1234");
        // Игнорируем поле пароля и ролей, т.к. аутентификация не используется
        return customer;
    }

    public static Order createTestOrder() {
        Customer customer = createTestCustomer();
        Product product = createTestProduct();

        Order order = new Order();
        order.setId(1L);
        order.setDate(new Date());
        order.setTotalPrice(299.99);
        order.setStatus(OrderStatus.NEW);
        order.setCustomer(customer);
        order.setProducts(Collections.singletonList(product));
        order.setAddress(customer.getAddress());
        return order;
    }

    public static List<Order> createTestOrdersList() {
        List<Order> orders = new ArrayList<>();
        orders.add(createTestOrder()); // Удалены параметры, поскольку метод createTestOrder теперь их не принимает
        // можно добавить еще заказы по необходимости
        return orders;
    }


    public static Product createTestProduct() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setDescription("A product description.");
        product.setPrice(299.99);
        product.setQuantityInStock(100);
        // Игнорируем связанные отзывы и заказы для упрощения
        return product;
    }

    public static Review createTestReview(Product product) {
        Review review = new Review();
        review.setId(1L);
        review.setRating(5);
        review.setText("Great product!");
        review.setProduct(product);
        return review;
    }


}