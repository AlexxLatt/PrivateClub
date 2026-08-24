package com.example.privateClub.repository;

import com.example.privateClub.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode,Long> {

    @Query("SELECT q FROM QrCode q WHERE q.uUid = :qrCodeId")
    Optional<QrCode> findByUUid(@Param("qrCodeId") UUID qrCodeId);

}
