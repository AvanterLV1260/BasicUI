package lv.bootcamp.shelter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lv.bootcamp.shelter.model.AnimalStatus;
import lv.bootcamp.shelter.model.AnimalType;

/**
 * Response body for a single animal returned by the API.
 * {@code adoptionNote} is only populated for ADMIN callers (see AnimalService#toResponse) —
 * everyone else just sees the plain {@code status}.
 */
public record AnimalResponse(
        @Schema(description = "Id of the animal", example = "1")
        Long id,

        @Schema(description = "Name of the animal", example = "Luna")
        String name,

        @Schema(description = "Type of the animal", example = "CAT")
        AnimalType type,

        @Schema(description = "Breed", example = "British Shorthair")
        String breed,

        @Schema(description = "Age in years", example = "2")
        Integer age,

        @Schema(description = "Short description of the animal", example = "Calm and affectionate")
        String description,

        @Schema(description = "AVAILABLE or ADOPTED", example = "AVAILABLE")
        AnimalStatus status,

        @Schema(description = "Path or URL of the animal picture", example = "/images/animals/Luna.jpeg")
        String imageUrl,

        @Schema(description = "Adoption date text, only filled when the animal is adopted",
                example = "adopted on 2026-12-10")
        String adoptionNote
) {}
