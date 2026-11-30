package service;

import api.AdminResource;
import model.Customer;
import model.IRoom;

import java.util.ArrayList;
import java.util.Collection;

public class CustomerService {
    private static CustomerService instance = null;
    private static Collection<Customer> customers = new ArrayList<>();
    private CustomerService() {};
    public static CustomerService getInstance() {
        return instance;
    }
    public final static void addCustomer(String email, String firstName, String lastName) {
        customers.add(new Customer(firstName, lastName, email));
    }
    public final static Customer getCustomer(String customerEmail) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(customerEmail)) {
                return customer;
            }
        }
        return null;
    }
    public final static Collection<Customer> getAllCustomers() {
        return customers;
    }
}
