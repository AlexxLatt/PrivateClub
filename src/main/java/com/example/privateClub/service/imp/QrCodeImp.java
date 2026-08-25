package com.example.privateClub.service.imp;

import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.dto.mapper.QrCodeMapper;
import com.example.privateClub.dto.request.CreateParticipantDto;
import com.example.privateClub.dto.request.CreateQrCodeDto;
import com.example.privateClub.dto.request.UpdateQrCodeDto;
import com.example.privateClub.entity.QrCode;
import com.example.privateClub.exception.BadRequestException;
import com.example.privateClub.exception.NotFoundException;
import com.example.privateClub.repository.QrCodeRepository;
import com.example.privateClub.service.QrCodeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class QrCodeImp implements QrCodeService {

    private final QrCodeRepository qrCodeRepository;

    @Override
    public QrCodeDto update(UpdateQrCodeDto dto, Long id) {

        QrCode exsist = qrCodeRepository.findById(id).orElseThrow(() -> new NotFoundException("QrCode с id=" + id + " не найден"));

        exsist.setUuid(dto.uuid());

        qrCodeRepository.save(exsist);

        return QrCodeMapper.toDto(exsist);
    }

    @Override
    public QrCodeDto get(Long id) {

        QrCode qrCode = qrCodeRepository.findById(id).orElseThrow(() -> new NotFoundException("QrCode с id=" + id + " не найден"));

        return QrCodeMapper.toDto(qrCode);

    }

    @Override
    public List<QrCodeDto> getAll() {

        List<QrCode> qrCodes = qrCodeRepository.findAll();
        List<QrCodeDto> qrCodeDtos = new ArrayList<>();

        if (qrCodes == null) {

            throw new NotFoundException("Qr кодов нет в системе");

        }

        for (QrCode qrCode : qrCodes) {

            qrCodeDtos.add(QrCodeMapper.toDto(qrCode));
        }

        return qrCodeDtos;

    }

    @Override
    public void delete(Long id) {
        QrCode qrCode = qrCodeRepository.findById(id).orElseThrow(() -> new NotFoundException("QrCode с id=" + id + " не найден"));
        qrCodeRepository.delete(qrCode);
    }

    @Override
    public QrCodeDto create(CreateQrCodeDto dto) {

        QrCode qrCode = new QrCode();

        if (qrCodeRepository.findByUuid(dto.uuid()).isPresent()) {
            throw new BadRequestException("QR-код с таким UUID уже существует");
        }

        qrCode.setUuid(dto.uuid());

        qrCodeRepository.save(qrCode);

        return QrCodeMapper.toDto(qrCode);

    }
}
