package com.community.petrescue.controller;

import com.community.petrescue.dto.PetRequest;
import com.community.petrescue.entity.Pet;
import com.community.petrescue.service.PetService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "*")
public class PetController {
    private final PetService service;
    public PetController(PetService service) { this.service = service; }
    @GetMapping public List<Pet> all() { return service.findAll(); }
    @GetMapping("/{id}") public Pet one(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping public ResponseEntity<Pet> create(@Valid @RequestBody PetRequest body) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(body)); }
    @PutMapping("/{id}") public Pet update(@PathVariable Integer id, @Valid @RequestBody PetRequest body) { return service.update(id, body); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Integer id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
