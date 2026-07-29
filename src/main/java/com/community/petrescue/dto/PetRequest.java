package com.community.petrescue.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PetRequest(
    @NotBlank(message = "namaPet wajib diisi") @Size(max = 100) String namaPet,
    @NotBlank(message = "jenisPet wajib diisi") @Size(max = 50) String jenisPet,
    @NotBlank(message = "statusPet wajib diisi") @Size(max = 50) String statusPet,
    @Size(max = 255) String fotoPet
) {}
