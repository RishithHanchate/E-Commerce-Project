package project1;

import java.util.Objects;

public class Admin {
    private final int id;
    private final String name;
    private final String email;

    public Admin(int id, String name, String email) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Admin name is required.");
        this.email = Objects.requireNonNull(email, "Admin email is required.");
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
