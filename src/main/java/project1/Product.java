package project1;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private final int id;
    private final String name;
    private BigDecimal price;
    private int stockQuantity;

    public Product(int id, String name, BigDecimal price, int stockQuantity) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Product name is required.");
        setPrice(price);
        setStockQuantity(stockQuantity);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public final void setPrice(BigDecimal price) {
        Objects.requireNonNull(price, "Price is required.");
        if (price.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public final void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
        this.stockQuantity = stockQuantity;
    }
}
