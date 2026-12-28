package com.LabOps.LabOps.lab.controller;

import com.LabOps.LabOps.lab.dto.LabRequestDTO;
import com.LabOps.LabOps.lab.dto.LabResponseDTO;
import com.LabOps.LabOps.lab.service.LabService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/labs")
public class LabController {

    private final LabService labService;

    public LabController(LabService labService) {
        this.labService = labService;
    }

    @PostMapping
    public ResponseEntity<LabResponseDTO> createLab(@Valid @RequestBody LabRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(labService.createLab(dto));
    }

    @GetMapping
    public ResponseEntity<List<LabResponseDTO>> getAllLabs(){

        List<LabResponseDTO> response= labService.getAllLabs();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabResponseDTO> getLabById(@PathVariable Long id){

        LabResponseDTO response = labService.getLabById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabResponseDTO> updateLab(
            @PathVariable Long id,
            @Valid @RequestBody LabRequestDTO dto) {

        LabResponseDTO response = labService.updateLab(dto,id);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLab(@PathVariable Long id) {

        labService.deleteLab(id);

        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{labId}/manager/{managerUserId}")
    public ResponseEntity<Void> assignManager(@PathVariable Long labId, @PathVariable Long managerUserId){
        labService.assignManager(labId, managerUserId);

        return ResponseEntity.noContent().build();
    }
}
