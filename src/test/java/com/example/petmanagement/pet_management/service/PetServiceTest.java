package com.example.petmanagement.pet_management.service;

import com.example.petmanagement.pet_management.dto.PetDto;
import com.example.petmanagement.pet_management.dto.PetRequest;
import com.example.petmanagement.pet_management.dto.PetResponse;
import com.example.petmanagement.pet_management.model.Pet;
import com.example.petmanagement.pet_management.repository.PetRepository;
import com.example.petmanagement.pet_management.service.impl.PetServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PetServiceTest {

    private PetRepository petRepository;
    private PetService petService;

    @BeforeEach
    void setUp() {
        petRepository = Mockito.mock(PetRepository.class);
        petService = new PetServiceImpl(petRepository);
    }

    @Test
    void createPet_shouldGenerateIdAndSave() {
        PetRequest pet = new PetRequest( "Scimmia", "Monkey", 3, "Alice");

        Pet saved = new Pet(1L, "Scimmia", "Monkey", 3, "Alice");
        when(petRepository.save(any())).thenReturn(saved);

        PetResponse result = petService.createPet(pet);

        assertNotNull(result.getId());
        assertEquals("Scimmia", result.getName());
        verify(petRepository, times(1)).save(any(Pet.class));
    }

    @Test
    void findById_shouldReturnPetIfExists() {
        Pet pet = new Pet(1L, "Mila", "Cat", 2, "Bob");
        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));

        PetResponse result = petService.getPetById(1L);

        assertNotNull(result);
        assertEquals("Mila", result.getName());
        assertEquals("Cat", result.getSpecies());
        assertEquals(2, result.getAge());
        assertEquals("Bob", result.getOwnerName());
    }
    @Test
    void updatePet_shouldUpdateAndReturnResponse() {
        // given
        Pet existing = new Pet(1L, "Milo", "Cat", 2, "Bob");
        PetDto updateRequest = new PetDto(1L,"Max", "Dog", 3, "Alice");

        Pet updated = new Pet(1L, "Max", "Dog", 3, "Alice");

        when(petRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(petRepository.save(any(Pet.class))).thenReturn(updated);

        // when
        PetResponse result = petService.updatePet(1L, updateRequest);

        // then
        assertNotNull(result);
        assertEquals("Max", result.getName());
        assertEquals("Dog", result.getSpecies());
        assertEquals(3, result.getAge());
        assertEquals("Alice", result.getOwnerName());
    }
    @Test
    void deletePet_shouldDeleteIfExists() {
        Pet pet = new Pet(1L, "Milo", "Cat", 2, "Bob");
        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));

        petService.deletePet(1L);

        verify(petRepository, times(1)).deleteById(1L);
    }

}
