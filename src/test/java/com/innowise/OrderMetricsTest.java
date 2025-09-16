package com.innowise;

import com.innowise.enums.Category;
import com.innowise.enums.OrderStatus;
import com.innowise.model.Customer;
import com.innowise.model.Order;
import com.innowise.model.OrderItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class OrderMetricsTest {

    private OrderMetrics metrics;
    private List<Order> orders;

    @BeforeEach
    void setUp() {
        metrics = new OrderMetrics();

        Customer c1 = Customer.builder()
                .customerId("c1")
                .name("Alice")
                .email("alice@example.com")
                .registeredAt(LocalDateTime.now())
                .age(30)
                .city("New York")
                .build();

        Customer c2 = Customer.builder()
                .customerId("c2")
                .name("Bob")
                .email("bob@example.com")
                .registeredAt(LocalDateTime.now())
                .age(25)
                .city("Los Angeles")
                .build();

        Customer c3 = Customer.builder()
                .customerId("c3")
                .name("Charlie")
                .email("charlie@example.com")
                .registeredAt(LocalDateTime.now())
                .age(35)
                .city("Chicago")
                .build();

        OrderItem laptop = OrderItem.builder()
                .productName("Laptop")
                .quantity(1)
                .price(1000.0)
                .category(Category.ELECTRONICS)
                .build();

        OrderItem mouse = OrderItem.builder()
                .productName("Mouse")
                .quantity(2)
                .price(25.0)
                .category(Category.ELECTRONICS)
                .build();

        OrderItem book = OrderItem.builder()
                .productName("Book")
                .quantity(3)
                .price(15.0)
                .category(Category.BOOKS)
                .build();

        OrderItem tShirt = OrderItem.builder()
                .productName("T-Shirt")
                .quantity(5)
                .price(20.0)
                .category(Category.CLOTHING)
                .build();

        orders = Arrays.asList(
                Order.builder().orderId("o1").customer(c1).items(Arrays.asList(laptop, mouse)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o2").customer(c2).items(Arrays.asList(book)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o3").customer(c1).items(Arrays.asList(tShirt)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o4").customer(c1).items(Arrays.asList(laptop)).status(OrderStatus.CANCELLED).build(),
                Order.builder().orderId("o5").customer(c2).items(Arrays.asList(mouse, book)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o6").customer(c1).items(Arrays.asList(book)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o7").customer(c1).items(Arrays.asList(tShirt)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o8").customer(c1).items(Arrays.asList(laptop)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o9").customer(c1).items(Arrays.asList(mouse)).status(OrderStatus.DELIVERED).build(),
                Order.builder().orderId("o10").customer(c3).items(Arrays.asList(book)).status(OrderStatus.NEW).build()
        );
    }

    @Test
    void testGetUniqueCities() {
        Set<String> cities = metrics.getUniqueCities(orders);
        assertEquals(3, cities.size());
        assertTrue(cities.contains("New York"));
        assertTrue(cities.contains("Los Angeles"));
        assertTrue(cities.contains("Chicago"));
    }

    @Test
    void testGetTotalIncomeForCompletedOrders() {
        double income = metrics.getTotalIncomeForCompletedOrders(orders);
        assertEquals(2485.0, income, 0.01);
    }

    @Test
    void testGetMostPopularProductBySales() {
        String product = metrics.getMostPopularProductBySales(orders);
        assertEquals("Book", product);
    }

    @Test
    void testGetAverageCheckForDeliveredOrders() {
        double avg = metrics.getAverageCheckForDeliveredOrders(orders);
        assertEquals(310.625, avg, 0.01);
    }

    @Test
    void testGetCustomersWithMoreThanFiveOrders() {
        List<Customer> customers = metrics.getCustomersWithMoreThanFiveOrders(orders);
        assertEquals(1, customers.size());
        assertEquals("Alice", customers.get(0).getName());
    }
}