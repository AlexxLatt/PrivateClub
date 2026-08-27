package com.example.privateClub.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public record QrCodeDto(
        Long id,
        UUID qrCode,
        ParticipantDto participantDto) {
}
