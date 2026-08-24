package com.example.privateClub.dto;

import java.util.UUID;

public  record QrCodeDto(Long id, UUID qrCode, ParticipantDto participantDto) {
}
