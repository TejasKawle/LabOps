package com.LabOps.LabOps.lab.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LabRequestDTO {

    @NotBlank(message = "Lab name is required")
    @Size(max = 150, message = "Lab name cannot exceed 150 characters")
    private String name;

    @NotBlank(message = "Lab location is required")
    @Size(max = 255, message = "Lab location cannot exceed 255 characters")
    private String location;

    @NotNull(message = "Lab capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;
}