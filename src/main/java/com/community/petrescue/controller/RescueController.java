package com.community.petrescue.controller;

import com.community.petrescue.dto.*;
import com.community.petrescue.service.RescueService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rescues")
@CrossOrigin(origins = "*")
public class RescueController {
    private final RescueService service;
    public RescueController(RescueService service) { this.service = service; }
    @GetMapping public List<RescueResponse> all() { return service.findAll(); }
    @PostMapping public ResponseEntity<RescueResponse> create(@Valid @RequestBody RescueRequest body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(body));
    }
}
