package com.example.privateClub.service;

import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.entity.Participant;

import java.util.List;
import java.util.UUID;

public interface ParticipantService {

   ParticipantDto get(UUID id);

   List<ParticipantDto> getAll();

   ParticipantDto create(Participant participant);

   ParticipantDto update(Participant participant, Long id);

   void delete(Long id);

}
