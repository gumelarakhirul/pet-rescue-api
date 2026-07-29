package com.community.petrescue.dto;

public record RescueResponse(Integer idRescue, Integer idPet, String namaPet,
                                 String lngLoc, String latLoc) {}
