package com.example.privateClub.dto.request;

import jakarta.validation.constraints.Size;

public record UpdateParticipantDto(

        @Size(min = 2, max = 50)
        String firstName,
        @Size(min = 2, max = 50)
        String lastName
) {
}
