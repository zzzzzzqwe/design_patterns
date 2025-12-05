package org.example;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Shop {

    public static void main(String[] args) {
        CustomerBuilder cb = new CustomerBuilder();
        cb.id("1");
        cb.email("asd@");
        cb.name("dmitrii");
        cb.build();
        CustomerBuilder cb2 = new CustomerBuilder();
        cb.withIdentity("2","Sergey").email("@asd");

        Product p = new Product("CD2", "test", 123);
        ProductBuilder pb1 = new ProductBuilder();

        pb1.cloneFrom(p);
        System.out.println(p.getId());


        // Consumer<Integer> test = t -> System.out.println(t);

        ShopBuilder shop = new ShopBuilder();
//        shop.product((ProductBuilder p) -> p.id("123"));
//        shop.product((ProductBuilder p) -> {});
//        shop.customer((CustomerBuilder c) -> c....);
//        shop.customer((CustomerBuilder c) -> c....);
//        shop.customer((CustomerBuilder c) -> c....);
//        Shop1 shopModel = shop.build();

        shop.product(d -> d.id("123").name("dmitrii").price(21));
        shop.product(d -> d.id("test").name("dmitrii").price(21));
        // shop.product(d -> {});
        shop.customer(d1 -> d1.id("321").name("oleg"));
        shop.customer(d1 -> d1.id("123").name("oleg"));
        Shop1 shop2 = shop.build();
        System.out.println(shop2);

    }
}

// Immutable
final class Customer {

    private final String id;
    private final String name;
    private final String email;

    Customer(String id, String name, String email) {

        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {

        return id;
    }

    public String getName() {

        return name;
    }

    public String getEmail() {

        return email;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

// Immutable
final class Product {

    private final String id;
    private final String name;
    private final double price;

    Product(String id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {

        return id;
    }

    public String getName() {

        return name;
    }

    public double getPrice() {

        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}

final class Order {

    private final String orderNo;
    private final Customer customer;
    private final Product product;
    private final int quantity;

    Order(String orderNo, Customer customer, Product product, int quantity) {

        this.orderNo = orderNo;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    public String getOrderNo() {

        return orderNo;
    }

    public Customer getCustomer() {

        return customer;
    }

    public Product getProduct() {

        return product;
    }

    public int getQuantity() {

        return quantity;
    }
}

// Mutable
final class MutableCustomer {

    String id;
    String name;
    String email;
}

final class MutableProduct {

    String id;
    String name;
    Double price;
}

final class MutableOrder {

    String orderNo;
    Customer customer;
    Product product;
    Integer quantity;
}



class Shop1 {
    private final List<Customer> customers;
    private final List<Product> products;

    public Shop1(List<Customer> customers, List<Product> products) {
        this.customers = customers;
        this.products = products;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "Shop1{" +
                "customers=" + customers +
                ", products=" + products +
                '}';
    }
}

// Builders
final class ShopBuilder {

    private final List<CustomerBuilder> customerBuilders = new ArrayList<>();
    private final List<ProductBuilder> productBuilders = new ArrayList<>();

    // каждый вызов создаёт НОВЫЙ ProductBuilder
    public ShopBuilder product(Consumer<ProductBuilder> c) {
        ProductBuilder pb = new ProductBuilder();
        c.accept(pb);
        productBuilders.add(pb);
        return this;
    }

    // каждый вызов создаёт НОВЫЙ CustomerBuilder
    public ShopBuilder customer(Consumer<CustomerBuilder> c) {
        CustomerBuilder cb = new CustomerBuilder();
        c.accept(cb);
        customerBuilders.add(cb);
        return this;
    }

    public Shop1 build() {
        List<Product> products = new ArrayList<>();
        for (ProductBuilder pb : productBuilders) {
            products.add(pb.build());    // здесь сработает валидация ProductBuilder-а
        }

        List<Customer> customers = new ArrayList<>();
        for (CustomerBuilder cb : customerBuilders) {
            customers.add(cb.build());   // и здесь валидация CustomerBuilder-а
        }

        return new Shop1(customers, products);
    }
}

final class CustomerBuilder {

    private final MutableCustomer m = new MutableCustomer();
    private final List<String> errors = new ArrayList<>();
    private final Throwable creationSite = new Throwable();

    public CustomerBuilder id(String id) {

        if (id == null || id.isBlank()) {
            errors.add("id empty");
        } else {
            m.id = id;
        }

        return this;
    }

    public CustomerBuilder name(String name) {

        if (name == null || name.isBlank()) {
            errors.add("name empty");
        } else {
            m.name = name;
        }

        return this;
    }

    public CustomerBuilder email(String email) {

        if (email == null || email.isBlank()) {
            errors.add("email empty");
        } else if (!email.contains("@")) {
            errors.add("email invalid");
        } else {
            m.email = email;
        }

        return this;
    }

    public CustomerBuilder withIdentity(String id, String name) {

        id(id);
        name(name);

        return this;
    }

    public Customer build() {

        if (m.id == null) {
            errors.add("Customer.id not set");
        }

        if (m.name == null) {
            errors.add("Customer.name not set");
        }

//        if (m.email == null) {
//            errors.add("Customer.email not set");
//        }

        if (!errors.isEmpty()) {
            throw buildAggregateError("Customer");
        }

        return new Customer(m.id, m.name, m.email);
    }

    private IllegalStateException buildAggregateError(String who) {

        StackTraceElement where = findCreationPoint();
        String at = where.getFileName() + ":" + where.getLineNumber();
        StringBuilder sb = new StringBuilder();
        sb.append(who)
                .append(" build failed at ")
                .append(at)
                .append(":\n");

        for (String e : errors) {
            sb.append(" - ")
                    .append(e)
                    .append("\n");
        }

        return new IllegalStateException(sb.toString());
    }

    private StackTraceElement findCreationPoint() {

        StackTraceElement[] st = creationSite.getStackTrace();

        if (st.length > 1) {
            return st[1];
        }

        return st[0];
    }
}

final class ProductBuilder {

    private final MutableProduct m = new MutableProduct();
    private final List<String> errors = new ArrayList<>();
    private final Throwable creationSite = new Throwable();

    public ProductBuilder id(String id) {

        if (id == null || id.isBlank()) {
            errors.add("id empty");
        } else {
            m.id = id;
        }

        return this;
    }

    public ProductBuilder name(String name) {

        if (name == null || name.isBlank()) {
            errors.add("name empty");
        } else {
            m.name = name;
        }

        return this;
    }

    public ProductBuilder price(double price) {

        if (price < 0) {
            errors.add("price < 0");
        } else {
            m.price = price;
        }

        return this;
    }

    // === высокоуровневая функция: копирование свойств из готового продукта ===
    public ProductBuilder cloneFrom(Product other) {

        if (other == null) {
            errors.add("cloneFrom: other == null");
            return this;
        }

        id(other.getId());
        name(other.getName());
        price(other.getPrice());

        return this;
    }

    public Product build() {

        if (m.id == null) {
            errors.add("Product.id not set");
        }

        if (m.name == null) {
            errors.add("Product.name not set");
        }

        if (m.price == null) {
            errors.add("Product.price not set");
        }

        if (!errors.isEmpty()) {
            throw buildAggregateError("Product");
        }

        return new Product(m.id, m.name, m.price);
    }

    private IllegalStateException buildAggregateError(String who) {

        StackTraceElement where = findCreationPoint();
        String at = where.getFileName() + ":" + where.getLineNumber();
        StringBuilder sb = new StringBuilder();
        sb.append(who)
                .append(" build failed at ")
                .append(at)
                .append(":\n");

        for (String e : errors) {
            sb.append(" - ")
                    .append(e)
                    .append("\n");
        }

        return new IllegalStateException(sb.toString());
    }

    private StackTraceElement findCreationPoint() {

        StackTraceElement[] st = creationSite.getStackTrace();

        if (st.length > 1) {
            return st[1];
        }

        return st[0];
    }
}

final class OrderBuilder {

    private final MutableOrder m = new MutableOrder();
    private final List<String> errors = new ArrayList<>();
    private final Throwable creationSite = new Throwable();

    public OrderBuilder orderNo(String orderNo) {

        if (orderNo == null || orderNo.isBlank()) {
            errors.add("orderNo empty");
        } else {
            m.orderNo = orderNo;
        }

        return this;
    }

    public OrderBuilder customer(Customer customer) {

        if (customer == null) {
            errors.add("customer null");
        } else {
            m.customer = Objects.requireNonNull(customer);
        }

        return this;
    }

    public OrderBuilder product(Product product) {

        if (product == null) {
            errors.add("product null");
        } else {
            m.product = Objects.requireNonNull(product);
        }

        return this;
    }

    public OrderBuilder quantity(int quantity) {

        if (quantity <= 0) {
            errors.add("quantity <= 0");
        } else {
            m.quantity = quantity;
        }

        return this;
    }

    public OrderBuilder forCustomerAndProduct(Customer customer, Product product) {

        customer(customer);
        product(product);

        return this;
    }

    public Order build() {

        if (m.orderNo == null) {
            errors.add("Order.orderNo not set");
        }

        if (m.customer == null) {
            errors.add("Order.customer not set");
        }

        if (m.product == null) {
            errors.add("Order.product not set");
        }

        if (m.quantity == null) {
            errors.add("Order.quantity not set");
        }

        if (!errors.isEmpty()) {
            throw buildAggregateError("Order");
        }

        return new Order(m.orderNo, m.customer, m.product, m.quantity);
    }

    private IllegalStateException buildAggregateError(String who) {

        StackTraceElement where = findCreationPoint();
        String at = where.getFileName() + ":" + where.getLineNumber();
        StringBuilder sb = new StringBuilder();
        sb.append(who)
                .append(" build failed at ")
                .append(at)
                .append(":\n");

        for (String e : errors) {
            sb.append(" - ")
                    .append(e)
                    .append("\n");
        }

        return new IllegalStateException(sb.toString());
    }

    private StackTraceElement findCreationPoint() {

        StackTraceElement[] st = creationSite.getStackTrace();

        if (st.length > 1) {
            return st[1];
        }

        return st[0];
    }
}

//
final class OrderScope {

    private final Customer defaultCustomer;
    private final int defaultQuantity;

    public OrderScope(Customer defaultCustomer, int defaultQuantity) {

        this.defaultCustomer = Objects.requireNonNull(defaultCustomer);
        this.defaultQuantity = defaultQuantity;
    }

    public OrderBuilder create(Product product, String orderNo) {

        return new OrderBuilder()
                .orderNo(orderNo)
                .forCustomerAndProduct(defaultCustomer, product)
                .quantity(defaultQuantity);
    }

    public OrderBuilder create(Product product, String orderNo, Consumer<OrderBuilder> configurator) {

        OrderBuilder ob = create(product, orderNo);

        if (configurator != null) {
            configurator.accept(ob);
        }

        return ob;
    }
}
