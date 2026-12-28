package com.LabOps.LabOps.lab.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LabMemberResponseDTO {
    private Long userId;
    private String fullName;
    private String email;
    private LocalDateTime assignedAt;
}