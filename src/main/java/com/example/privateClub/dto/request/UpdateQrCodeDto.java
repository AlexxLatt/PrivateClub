package com.example.privateClub.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UpdateQrCodeDto(

        @NotNull(message = "UUID обязателен")
        UUID uuid

) {
}