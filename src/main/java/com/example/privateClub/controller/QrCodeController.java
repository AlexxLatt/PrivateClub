package com.example.privateClub.controller;


import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.entity.QrCode;
import com.example.privateClub.repository.QrCodeRepository;
import com.example.privateClub.service.imp.ParticipantImp;
import com.example.privateClub.service.imp.QrCodeImp;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@AllArgsConstructor
@RestController
@RequestMapping(path = "/api/v1/qrCods")
public class QrCodeController {

    private  final  QrCodeImp qrCodeService;

    @GetMapping("/{id}")
    public QrCodeDto getQrCode(@PathVariable Long id){
        return qrCodeService.get(id);
    }

    @GetMapping()
    public List<QrCodeDto> getAllQrCodes(){
        return qrCodeService.getAll();
    }

    @PostMapping()
    public QrCodeDto createQrCode(@RequestBody QrCode qrCode){
        return qrCodeService.create(qrCode);
    }


    @PutMapping("/{id}")
    public QrCodeDto updateQrCode(@RequestBody QrCode qrCode , @PathVariable Long id){
        return qrCodeService.update(qrCode,id);
    }

    @DeleteMapping("/{id}")
    public void deleteQrCode(@PathVariable Long id){
        qrCodeService.delete(id);
    }

}
