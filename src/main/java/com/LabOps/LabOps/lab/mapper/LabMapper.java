package com.LabOps.LabOps.lab.mapper;

import com.LabOps.LabOps.lab.dto.LabRequestDTO;
import com.LabOps.LabOps.lab.dto.LabResponseDTO;
import com.LabOps.LabOps.lab.entity.Lab;

public class LabMapper {

    public static Lab toEntity(LabRequestDTO dto){

        Lab lab = new Lab();
        lab.setName(dto.getName());
        lab.setLocation(dto.getLocation());
        lab.setActive(true);
        lab.setCapacity(dto.getCapacity());

        return lab;

    }

    public static LabResponseDTO toDto(Lab lab){

        LabResponseDTO dto= new LabResponseDTO();

        dto.setId(lab.getId());
        dto.setName(lab.getName());
        dto.setLocation(lab.getLocation());
        dto.setCapacity(lab.getCapacity());
        dto.setActive(lab.isActive());

        return dto;

    }
}
