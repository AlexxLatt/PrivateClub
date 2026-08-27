package com.example.privateClub.dto.mapper;

import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.entity.Participant;

public class ParticipantMapper {

    public static ParticipantDto toDto(Participant p) {
        return new ParticipantDto(
                p.getId(),
                p.getFirstName(),
                p.getLastName()
        );
    }


}
