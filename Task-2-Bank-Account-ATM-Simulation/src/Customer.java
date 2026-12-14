
public class Customer {

    private String customerId;
    private String name;
    private String pin;

    public Customer(String customerId, String name, String pin) {

        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }

        this.customerId = customerId;
        this.name = name;
        this.pin = pin;
    }

    public void verifyPIN(String enteredPIN) throws InvalidPINException {

        if (!pin.equals(enteredPIN)) {
            throw new InvalidPINException("Invalid PIN! Please try again.");
        }

        System.out.println("PIN verified successfully!");
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

