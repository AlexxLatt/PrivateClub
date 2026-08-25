package com.example.privateClub.service.imp;


import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.dto.mapper.ParticipantMapper;
import com.example.privateClub.dto.request.CreateParticipantDto;
import com.example.privateClub.dto.request.UpdateParticipantDto;
import com.example.privateClub.entity.Participant;
import com.example.privateClub.entity.QrCode;
import com.example.privateClub.exception.BadRequestException;
import com.example.privateClub.repository.ParticipantRepository;
import com.example.privateClub.repository.QrCodeRepository;
import com.example.privateClub.service.ParticipantService;
import com.example.privateClub.exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ParticipantImp implements ParticipantService {


    private final QrCodeRepository qrCodeRepository;

    private final ParticipantRepository participantRepository;


    @Override
    public ParticipantDto get(UUID id) {

        Participant result = participantRepository.findByQrCodeID(id).orElseThrow(() -> new NotFoundException("Пользователя с таким qr кодом нет"));


        QrCode qrCode = qrCodeRepository.findByUuid(id).orElseThrow(() -> new NotFoundException("Такого qrCoda нет"));
        qrCode.setUuid(UUID.randomUUID());

        qrCodeRepository.save(qrCode);


        return ParticipantMapper.toDto(result);


    }

    @Override
    public List<ParticipantDto> getAll() {
        List<Participant> participants = participantRepository.findAll();

        List<ParticipantDto> participantDtos = new ArrayList<>();

        for (Participant participant : participants) {
            participantDtos.add(ParticipantMapper.toDto(participant));
        }
        return participantDtos;
    }

    public ParticipantDto create(CreateParticipantDto dto) {


        Participant entity = new Participant();

        entity.setFirstName(dto.firstName());
        entity.setLastName(dto.lastName());


        Participant savedParticipant = participantRepository.save(entity);

        return ParticipantMapper.toDto(savedParticipant);

    }


    public ParticipantDto update(UpdateParticipantDto dto, Long id) {

        Participant existing = participantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Участник с id=" + id + " не найден"));

        existing.setFirstName(dto.firstName());
        existing.setLastName(dto.lastName());

        participantRepository.save(existing);

        return ParticipantMapper.toDto(existing);
    }

    public void delete(Long id) {

        participantRepository.deleteById(id);

    }

}
