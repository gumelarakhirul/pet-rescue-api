package com.community.petrescue;

import com.community.petrescue.dto.PetRequest;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class PetRequestTest {
    @Test void blankNameIsRejected() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            assertThat(factory.getValidator().validate(new PetRequest(" ", "Kucing", "Sehat", null))).isNotEmpty();
        }
    }
}
