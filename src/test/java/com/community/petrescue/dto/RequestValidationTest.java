package com.community.petrescue.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RequestValidationTest {
    private static final ValidatorFactory FACTORY = Validation.buildDefaultValidatorFactory();
    private static final Validator VALIDATOR = FACTORY.getValidator();

    @AfterAll
    static void closeFactory() {
        FACTORY.close();
    }

    @Test
    void acceptsMaximumPetNameLengthAndOptionalPhoto() {
        assertTrue(VALIDATOR.validate(new PetRequest("A".repeat(100), "Cat", "Found", null)).isEmpty());
    }

    @Test
    void rejectsLongNamesAndBlankStatus() {
        assertEquals(1, VALIDATOR.validateProperty(
                new PetRequest("A".repeat(101), "Cat", "Found", null), "namaPet").size());
        assertEquals(1, VALIDATOR.validateProperty(
                new PetRequest("Milo", "Cat", "  ", null), "statusPet").size());
    }

    @Test
    void requiresAPositivePetIdAndBothCoordinates() {
        assertTrue(VALIDATOR.validate(new RescueRequest(1, "107.1", "-6.3")).isEmpty());
        assertEquals(1, VALIDATOR.validate(new RescueRequest(0, "107.1", "-6.3")).size());
        assertEquals(1, VALIDATOR.validate(new RescueRequest(null, "107.1", "-6.3")).size());
        assertEquals(2, VALIDATOR.validate(new RescueRequest(1, "", " ")).size());
    }
}
