package com.example.privateClub.controller;

import com.example.privateClub.dto.ParticipantDto;
import com.example.privateClub.entity.Participant;
import com.example.privateClub.service.imp.ParticipantImp;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/participants")
@AllArgsConstructor
public class ParticipantController {

    private final ParticipantImp participantService;

    @GetMapping("/{id}")
    public ParticipantDto enter(@PathVariable UUID id){
        return participantService.get(id);
    }

    @GetMapping()
    public List<ParticipantDto> getAllParticipant(){
        return participantService.getAll();
    }

    @PostMapping()
    public ParticipantDto createParticipant(@RequestBody Participant participant){
        return  participantService.create(participant);
    }



    @PutMapping("/{id}")
    public  ParticipantDto updateParticipant(@RequestBody Participant participant, @PathVariable Long id){
        return participantService.update(participant, id);
    }

    @DeleteMapping("/{id}")
    public void deleteParticipant(@PathVariable Long id){
        participantService.delete(id);
    }

}
