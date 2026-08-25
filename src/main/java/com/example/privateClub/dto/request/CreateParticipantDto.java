package com.example.privateClub.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

public record CreateParticipantDto(

        @NotBlank(message = "Имя обязательно")
        @Size(min = 2, max = 50)
        String firstName,

        @NotBlank(message = "Фамилия обязательна")
        @Size(min = 2, max = 50)
        String lastName
) {
}