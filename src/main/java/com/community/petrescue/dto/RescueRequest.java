package com.community.petrescue.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record RescueRequest(
    @NotNull @Positive Integer idPet,
    @NotBlank(message = "lngLoc wajib diisi") @Size(max = 50) String lngLoc,
    @NotBlank(message = "latLoc wajib diisi") @Size(max = 50) String latLoc
) {}
