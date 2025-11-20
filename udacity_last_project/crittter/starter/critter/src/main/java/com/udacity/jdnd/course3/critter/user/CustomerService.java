package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.pet.Pet;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> 
            new RuntimeException("Customer not found with id: " + id));
    }

    public Customer findByPetId(Long petId) {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
            .filter(c -> c.getPets().stream().anyMatch(p -> p.getId().equals(petId)))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Customer not found for pet id: " + petId));
    }
}
