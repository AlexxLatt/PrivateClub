package com.example.privateClub.controller;


import com.example.privateClub.dto.QrCodeDto;
import com.example.privateClub.dto.request.CreateQrCodeDto;
import com.example.privateClub.dto.request.UpdateQrCodeDto;
import com.example.privateClub.entity.QrCode;
import com.example.privateClub.service.QrCodeService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/qrCods")
@RequiredArgsConstructor
public class QrCodeController {

    private final QrCodeService qrCodeService;

    @GetMapping("/{id}")
    public QrCodeDto getQrCode(@PathVariable Long id) {
        return qrCodeService.get(id);
    }

    @PostMapping()
    public QrCodeDto createQrCode(@Valid @RequestBody CreateQrCodeDto qrCode) {
        return qrCodeService.create(qrCode);
    }


    @PutMapping("/{id}")
    public QrCodeDto updateQrCode(@Valid @RequestBody UpdateQrCodeDto qrCode, @PathVariable Long id) {
        return qrCodeService.update(qrCode, id);
    }

    @DeleteMapping("/{id}")
    public void deleteQrCode(@PathVariable Long id) {
        qrCodeService.delete(id);
    }

}
