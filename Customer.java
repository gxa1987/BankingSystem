// Each customer is represented by one object for this in-memory exercise.
public final class Customer {
    private final String name;

    public Customer(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name is required.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
