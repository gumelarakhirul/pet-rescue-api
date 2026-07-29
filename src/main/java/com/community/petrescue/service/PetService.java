package com.community.petrescue.service;

import com.community.petrescue.dto.PetRequest;
import com.community.petrescue.entity.Pet;
import com.community.petrescue.exception.ResourceNotFoundException;
import com.community.petrescue.repository.PetRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PetService {
    private final PetRepository repository;
    public PetService(PetRepository repository) { this.repository = repository; }

    public List<Pet> findAll() { return repository.findAll(); }
    public Pet findById(Integer id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pet tidak ditemukan")); }
    public Pet create(PetRequest request) { return repository.save(fill(new Pet(), request)); }
    public Pet update(Integer id, PetRequest request) { return repository.save(fill(findById(id), request)); }
    public void delete(Integer id) { repository.delete(findById(id)); }

    private Pet fill(Pet pet, PetRequest request) {
        pet.setNamaPet(request.namaPet().trim());
        pet.setJenisPet(request.jenisPet().trim());
        pet.setStatusPet(request.statusPet().trim());
        pet.setFotoPet(request.fotoPet());
        return pet;
    }
}
