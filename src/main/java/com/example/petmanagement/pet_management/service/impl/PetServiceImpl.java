package com.example.petmanagement.pet_management.service.impl;

import com.example.petmanagement.pet_management.dto.PetDto;
import com.example.petmanagement.pet_management.dto.PetRequest;
import com.example.petmanagement.pet_management.dto.PetResponse;
import com.example.petmanagement.pet_management.mappers.PetMapper;
import com.example.petmanagement.pet_management.model.Pet;
import com.example.petmanagement.pet_management.repository.PetRepository;
import com.example.petmanagement.pet_management.service.PetService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;

    @Override
    public List<PetResponse> getAllPets() {
        return PetMapper.INSTANCE.entityToResponse(petRepository.findAll());
    }

    @Override
    public PetResponse getPetById(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pet not found with id " + id));
        return PetMapper.INSTANCE.entityToResponse(pet);
    }

    @Override
    public PetResponse createPet(PetRequest pet) {
        return PetMapper.INSTANCE.entityToResponse(petRepository.save(PetMapper.INSTANCE.requestToEntity(pet)));
    }

    @Override
    public PetResponse updatePet(Long id, PetDto pet) {
        Pet existingPet = petRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pet not found with id " + id));

        existingPet.setName(pet.getName());
        existingPet.setSpecies(pet.getSpecies());
        existingPet.setAge(pet.getAge());
        existingPet.setOwnerName(pet.getOwnerName());

        return PetMapper.INSTANCE.entityToResponse(petRepository.save(existingPet));
    }

    @Override
    public void deletePet(Long id) {
        Pet existingPet = petRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pet not found with id " + id));
        petRepository.deleteById(existingPet.getId());
    }
}
