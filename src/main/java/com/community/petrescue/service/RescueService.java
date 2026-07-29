package com.community.petrescue.service;

import com.community.petrescue.dto.*;
import com.community.petrescue.entity.Rescue;
import com.community.petrescue.repository.RescueRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RescueService {
    private final RescueRepository repository;
    private final PetService petService;
    public RescueService(RescueRepository repository, PetService petService) {
        this.repository = repository; this.petService = petService;
    }

    @Transactional(readOnly = true)
    public List<RescueResponse> findAll() { return repository.findAll().stream().map(this::response).toList(); }
    public RescueResponse create(RescueRequest request) {
        Rescue value = new Rescue();
        value.setPet(petService.findById(request.idPet()));
        value.setLngLoc(request.lngLoc().trim());
        value.setLatLoc(request.latLoc().trim());
        return response(repository.save(value));
    }
    private RescueResponse response(Rescue value) {
        return new RescueResponse(value.getIdRescue(), value.getPet().getIdPet(),
            value.getPet().getNamaPet(), value.getLngLoc(), value.getLatLoc());
    }
}
