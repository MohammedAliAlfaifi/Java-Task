
package com.example.tasktrackersystem.bank;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class BankController {

    private List<Customer> customers = new ArrayList<>();

    @PostMapping("/add")
    public Customer addCustomer(@RequestBody Customer customer) {

        customers.add(customer);

        return customer;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {

        return customers;
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable int id,
            @RequestBody Customer newCustomer) {

        for (Customer customer : customers) {

            if (customer.getId() == id) {

                customer.setUsername(newCustomer.getUsername());

                customer.setBalance(newCustomer.getBalance());

                return customer;
            }
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable int id) {

        boolean deleted = customers.removeIf(
                customer -> customer.getId() == id
        );

        if (deleted) {
            return "Customer deleted successfully";
        }

        return "Customer not found";
    }

    @PutMapping("/{id}/deposit")
    public String deposit(
            @PathVariable int id,
            @RequestParam double amount) {

        for (Customer customer : customers) {

            if (customer.getId() == id) {

                if (amount <= 0) {
                    return "Invalid amount";
                }

                customer.setBalance(
                        customer.getBalance() + amount
                );

                return "Deposit successful. Balance: "
                        + customer.getBalance();
            }
        }

        return "Customer not found";
    }

    @PutMapping("/{id}/withdraw")
    public String withdraw(
            @PathVariable int id,
            @RequestParam double amount) {

        for (Customer customer : customers) {

            if (customer.getId() == id) {

                if (amount <= 0) {
                    return "Invalid amount";
                }

                if (customer.getBalance() < amount) {
                    return "Insufficient balance";
                }

                customer.setBalance(
                        customer.getBalance() - amount
                );

                return "Withdraw successful. Balance: "
                        + customer.getBalance();
            }
        }

        return "Customer not found";
    }
}
