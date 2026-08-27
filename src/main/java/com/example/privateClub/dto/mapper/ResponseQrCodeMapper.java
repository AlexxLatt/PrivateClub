package com.example.privateClub.dto.mapper;

import com.example.privateClub.dto.request.ResponseQrCodeDto;
import com.example.privateClub.entity.QrCode;

public class ResponseQrCodeMapper {

    public static ResponseQrCodeDto todo(QrCode q) {

        return new ResponseQrCodeDto(q.getUuid());
    }
}
