package com.example.petmanagement.pet_management.service;


import com.example.petmanagement.pet_management.dto.PetDto;
import com.example.petmanagement.pet_management.dto.PetRequest;
import com.example.petmanagement.pet_management.dto.PetResponse;
import com.example.petmanagement.pet_management.model.Pet;

import java.util.List;

public interface PetService {

    List<PetResponse> getAllPets();

    PetResponse getPetById(Long id);

    PetResponse createPet(PetRequest pet);

    PetResponse updatePet(Long id, PetDto pet);

    void deletePet(Long id);
}
