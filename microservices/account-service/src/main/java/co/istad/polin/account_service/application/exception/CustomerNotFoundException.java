package co.istad.polin.account_service.application.exception;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String customerId) {
        super("Customer not found with id: " + customerId);
    }
}