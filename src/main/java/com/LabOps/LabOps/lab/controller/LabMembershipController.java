package com.LabOps.LabOps.lab.controller;

import com.LabOps.LabOps.lab.dto.LabMemberResponseDTO;
import com.LabOps.LabOps.lab.dto.LabResponseDTO;
import com.LabOps.LabOps.lab.service.LabMembershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab-memberships")
@RequiredArgsConstructor
public class LabMembershipController {

    private final LabMembershipService membershipService;

    @PostMapping("/users/{userId}/labs/{labId}")
    public ResponseEntity<Void> assignUserToLab(@PathVariable Long userId, @PathVariable Long labId){

        membershipService.assignUserToLab(userId,labId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/labs/{labId}/users")
    public ResponseEntity<List<LabMemberResponseDTO>> getUsersByLab(@PathVariable Long labId){

        return ResponseEntity.ok(membershipService.getUsersByLab(labId));
    }

    @GetMapping("/users/{userId}/labs")
    public ResponseEntity<List<LabResponseDTO>> getLabsByUser(@PathVariable Long userId){

        return ResponseEntity.ok(membershipService.getLabsByUser(userId));
    }

    @DeleteMapping("/users/{userId}/labs/{labId}")
    public ResponseEntity<Void> removeUserFromLab(
            @PathVariable Long userId,
            @PathVariable Long labId) {

        membershipService.removeUserFromLab(userId, labId);
        return ResponseEntity.noContent().build();
    }
}
