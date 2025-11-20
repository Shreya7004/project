package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PetService {
    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository, CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public Pet save(Pet pet) {
        Pet savedPet = petRepository.save(pet);
        Customer owner = pet.getOwner();
        if (owner != null) {
            owner.getPets().add(savedPet);
            customerRepository.save(owner);
        }
        return savedPet;
    }

    public Pet findById(Long id) {
        return petRepository.findById(id).orElseThrow(() -> 
            new RuntimeException("Pet not found with id: " + id));
    }

    public List<Pet> findAll() {
        return petRepository.findAll();
    }

    public List<Pet> findByOwnerId(Long ownerId) {
        return petRepository.findByOwnerId(ownerId);
    }
}
