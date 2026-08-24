package com.example.privateClub.dto.mapper;

import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.entity.QrCode;

public class QrCodeMapper {

    public static QrCodeDto toDto(QrCode q) {
        return new QrCodeDto(
                q.getId(),
                q.getUUid(),
                ParticipantMapper.toDto(q.getParticipant())
        );
    }

}
