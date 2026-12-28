package com.LabOps.LabOps.lab.service;

import com.LabOps.LabOps.common.exception.DuplicateLabNameException;
import com.LabOps.LabOps.common.exception.InvalidLabManagerException;
import com.LabOps.LabOps.common.exception.ManagerAlreadyAssignedException;
import com.LabOps.LabOps.common.exception.ResourceNotFoundException;
import com.LabOps.LabOps.lab.dto.LabRequestDTO;
import com.LabOps.LabOps.lab.dto.LabResponseDTO;
import com.LabOps.LabOps.lab.entity.Lab;
import com.LabOps.LabOps.lab.mapper.LabMapper;
import com.LabOps.LabOps.lab.repository.LabRepository;
import com.LabOps.LabOps.user.entity.User;
import com.LabOps.LabOps.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabService {

    private final LabRepository labRepository;
    private final UserRepository userRepository;

    public LabService(LabRepository labRepository,UserRepository userRepository) {
        this.labRepository = labRepository;
        this.userRepository=userRepository;
    }

    public LabResponseDTO createLab(LabRequestDTO dto){
        Lab lab = LabMapper.toEntity(dto);
        String labName= dto.getName().trim();

        if(labRepository.existsByNameIgnoreCaseAndActiveTrue(labName)){
            throw new DuplicateLabNameException("Lab name already exist");
        }

        Lab savedLab = labRepository.save(lab);

        return LabMapper.toDto(savedLab);
    }

    public List<LabResponseDTO> getAllLabs(){

        List<Lab> labs = labRepository.findAllByActiveTrue();

        return labs.stream()
                .map(LabMapper::toDto)
                .toList();
    }

    public LabResponseDTO getLabById(Long id){

        Lab lab = labRepository.findByIdAndActiveTrue(id)
                .orElseThrow(()-> new ResourceNotFoundException("Lab not found with id :" +id));

        return LabMapper.toDto(lab);
    }

    public LabResponseDTO updateLab(LabRequestDTO dto, Long id)  {

        Lab lab = labRepository.findByIdAndActiveTrue(id)
                .orElseThrow(()-> new ResourceNotFoundException("Lab not found with the id "+id));

        String labName=dto.getName().trim();
        if (labRepository.existsByNameIgnoreCaseAndActiveTrueAndIdNot(
                labName, id)) {
            throw new DuplicateLabNameException("Lab name already exists");
        }

        lab.setName(dto.getName());
        lab.setLocation(dto.getLocation());
        lab.setCapacity(dto.getCapacity());

        Lab updatedLab = labRepository.save(lab);

        return LabMapper.toDto(updatedLab);
    }

    public void deleteLab(Long id) {

        Lab lab = labRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Lab not found with id: " + id));

        lab.setActive(false);

        labRepository.save(lab);
    }

    @Transactional
    public void assignManager(Long labId, Long managerId){

        Lab lab = labRepository.findByIdAndActiveTrue(labId)
                .orElseThrow(()-> new ResourceNotFoundException("lab not found"));

        User manager = userRepository.findByIdAndActiveTrue(managerId)
                .orElseThrow(()-> new ResourceNotFoundException(("User not found")));

        if(!manager.getRole().equals("LAB_MANAGER")){
            throw new InvalidLabManagerException("user must have LAB_MANAGER role");
        }

        if (labRepository.existsByManagerIdAndIdNot(managerId,labId)) {
            throw new ManagerAlreadyAssignedException(
                    "This user already manages another lab");
        }

        if (lab.getManager() != null &&
                !lab.getManager().getId().equals(managerId)) {
            throw new ManagerAlreadyAssignedException("This lab already has a manager");
        }
        lab.setManager(manager);
        labRepository.save(lab);
    }
}
