package com.example.privateClub.service;

import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.dto.request.CreateParticipantDto;
import com.example.privateClub.dto.request.ResponseQrCodeDto;
import com.example.privateClub.dto.request.UpdateParticipantDto;
import com.example.privateClub.entity.Participant;

import java.util.List;
import java.util.UUID;

public interface ParticipantService {

    ParticipantDto get(UUID id);

    ResponseQrCodeDto create(CreateParticipantDto participant);

    ParticipantDto update(UpdateParticipantDto participant, Long id);

    void delete(Long id);

}
