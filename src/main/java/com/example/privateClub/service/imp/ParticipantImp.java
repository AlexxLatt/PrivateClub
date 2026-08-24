package com.example.privateClub.service.imp;


import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.dto.mapper.ParticipantMapper;
import com.example.privateClub.entity.Participant;
import com.example.privateClub.entity.QrCode;
import com.example.privateClub.exception.BadRequestException;
import com.example.privateClub.repository.ParticipantRepository;
import com.example.privateClub.repository.QrCodeRepository;
import com.example.privateClub.service.ParticipantService;
import com.example.privateClub.exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ParticipantImp implements ParticipantService {


    private QrCodeRepository qrCodeRepository;

    private ParticipantRepository participantRepository;

    @Transactional
    @Override
    public ParticipantDto get(UUID id) {

        Participant result = participantRepository.findByQrCodeIdAndStatusTrue(id).orElseThrow(() -> new NotFoundException("Пользователя с таким qr кодом нет"));

        if(result!=null){

            QrCode qrCode = qrCodeRepository.findByUUid(id).orElseThrow(()-> new NotFoundException("Такого qrCoda нет"));
            qrCode.setUUid(UUID.randomUUID());

            qrCodeRepository.save(qrCode);


            return ParticipantMapper.toDto(result);


        }else {

            throw new NotFoundException("Такого пользователя нет");
        }
    }

    @Override
    public List<ParticipantDto> getAll() {
        List<Participant> participants = participantRepository.findAll();

        if(participants == null){
            throw new NotFoundException("В системе нет пользователей");
        }

        List<ParticipantDto> participantDtos = new ArrayList<>();

        for(Participant participant : participants){
            participantDtos.add(ParticipantMapper.toDto(participant));
        }
        return  participantDtos;
    }

    public ParticipantDto create(Participant participant){


        if (participant == null) {
            throw new BadRequestException("Данные пользователя не могут быть пустыми");
        }

        if (participant.getFirstName() == null || participant.getFirstName().isBlank()) {
            throw new BadRequestException("Нет имени пользователя");
        }

        if (participant.getLastName() == null || participant.getLastName().isBlank()) {
            throw new BadRequestException("Нет фамилии пользователя");
        }

        if (participant.getQrCods() != null) {
            for(QrCode incomingQr: participant.getQrCods()){

                incomingQr.setParticipant(participant);

            }

        }

        Participant savedParticipant =  participantRepository.save(participant);

        return ParticipantMapper.toDto(savedParticipant);

    }

    @Transactional
    public  ParticipantDto update(Participant participant, Long id){


        if (participant.getFirstName() == null || participant.getFirstName().isBlank()) {
            throw new BadRequestException("Нет имени пользователя");
        }

        if (participant.getLastName() == null || participant.getLastName().isBlank()) {
            throw new BadRequestException("Нет фамилии пользователя");
        }
        Participant existing = participantRepository.findById(id).orElseThrow(()-> new NotFoundException("Участник с id=" + id + " не найден"));

        if(participant.getQrCods() == null){


        }
        existing.setFirstName(participant.getFirstName());
        existing.setLastName(participant.getLastName());

        if (participant.getQrCods() != null) {


            for(QrCode incomingQr: participant.getQrCods()){

                if(incomingQr.getId() != null){

                    QrCode existingQr = qrCodeRepository.findById(incomingQr.getId())
                            .orElseThrow(() -> new NotFoundException("QR-код с id=" + incomingQr.getId() + " не найден"));

                    existingQr.setUUid(incomingQr.getUUid());
                    existingQr.setParticipant(existing);
                    qrCodeRepository.save(existingQr);

                }else {

                    QrCode newQr = new QrCode();
                    newQr.setUUid(incomingQr.getUUid());
                    newQr.setParticipant(existing);

                    qrCodeRepository.save(newQr);
                }

            }

        }


        participantRepository.save(existing);


       return ParticipantMapper.toDto(existing);

    }

    public void delete(Long id){

        participantRepository.deleteById(id);

    }

}
