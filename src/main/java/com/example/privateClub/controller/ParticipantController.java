package com.example.privateClub.controller;

import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.dto.request.CreateParticipantDto;
import com.example.privateClub.dto.request.ResponseQrCodeDto;
import com.example.privateClub.dto.request.UpdateParticipantDto;
import com.example.privateClub.service.ParticipantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/participants")
@RequiredArgsConstructor
public class ParticipantController {

    private final ParticipantService participantService;

    @GetMapping("/{id}")
    public ParticipantDto enter(@PathVariable UUID id) {
        return participantService.get(id);
    }

    @PostMapping()
    public ResponseQrCodeDto createParticipant(@Valid @RequestBody CreateParticipantDto participant) {
        return participantService.create(participant);
    }

    @PutMapping("/{id}")
    public ParticipantDto updateParticipant(@Valid @RequestBody UpdateParticipantDto participant, @PathVariable Long id) {
        return participantService.update(participant, id);
    }

    @DeleteMapping("/{id}")
    public void deleteParticipant(@PathVariable Long id) {
        participantService.delete(id);
    }

}
