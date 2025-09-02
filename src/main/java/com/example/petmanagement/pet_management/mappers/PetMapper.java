package com.example.petmanagement.pet_management.mappers;

import com.example.petmanagement.pet_management.dto.PetRequest;
import com.example.petmanagement.pet_management.dto.PetResponse;
import com.example.petmanagement.pet_management.model.Pet;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PetMapper {
    PetMapper INSTANCE = Mappers.getMapper(PetMapper.class);

    List<Pet> requestToEntity(List<PetRequest> request);

    Pet requestToEntity(PetRequest request);

    PetResponse entityToResponse(Pet pet);

    List<PetResponse> entityToResponse(List<Pet> pet);
}
