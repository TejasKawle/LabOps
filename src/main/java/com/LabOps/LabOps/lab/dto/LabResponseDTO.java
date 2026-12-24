package com.LabOps.LabOps.lab.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LabResponseDTO {

    private Long id;
    private String name;
    private String location;
    private Integer capacity;
    private boolean active;
}