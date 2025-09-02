package com.example.petmanagement.pet_management.repository.impl;

import com.example.petmanagement.pet_management.model.Pet;
import com.example.petmanagement.pet_management.repository.PetRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class PetRepositoryImplementation implements PetRepository {
    private final Map<Long, Pet> storage = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @PostConstruct
    public void init() {
        // Preload some sample pets
        save(new Pet(null, "Pluto", "Dog", 3, "Pippo"));
        save(new Pet(null, "Dante", "Cat", 2, "Davide"));
        save(new Pet(null, "Leone", "Rabbit", 1, "Andrea"));
    }
    @Override
    public Pet save(Pet pet) {
        if (pet.getId() == null) {
            pet.setId(idGenerator.incrementAndGet());
        }
        storage.put(pet.getId(), pet);
        return pet;
    }

    @Override
    public Optional<Pet> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Pet> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}
