package project1;

import java.util.Objects;

public class Customer {
    private final int id;
    private final String name;
    private final String email;

    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Customer name is required.");
        this.email = Objects.requireNonNull(email, "Customer email is required.");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
