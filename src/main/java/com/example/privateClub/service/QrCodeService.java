package com.example.privateClub.service;

import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.dto.request.CreateQrCodeDto;
import com.example.privateClub.dto.request.UpdateQrCodeDto;
import com.example.privateClub.entity.QrCode;

import java.util.List;

public interface QrCodeService {

    QrCodeDto update(UpdateQrCodeDto qrCode, Long id);

    QrCodeDto get(Long id);

    List<QrCodeDto> getAll();

    void delete(Long id);

    QrCodeDto create(CreateQrCodeDto qrCode);

}
