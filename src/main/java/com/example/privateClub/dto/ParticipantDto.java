package com.example.privateClub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParticipantDto(
        Long id,
        String firstName,
        String lastName
) {
}
