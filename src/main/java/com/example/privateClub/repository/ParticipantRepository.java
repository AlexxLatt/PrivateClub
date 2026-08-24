package com.example.privateClub.repository;

import com.example.privateClub.entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {

    @Query("SELECT p FROM Participant p JOIN p.qrCods q WHERE q.uUid = :qrCodeId ")
    Optional<Participant> findByQrCodeIdAndStatusTrue(@Param("qrCodeId") UUID qrCodeId);

}


