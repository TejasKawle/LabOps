package com.LabOps.LabOps.lab.repository;

import com.LabOps.LabOps.lab.entity.Lab;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LabRepository extends JpaRepository<Lab,Long> {

    List<Lab> findAllByActiveTrue();

    Optional<Lab> findByIdAndActiveTrue(Long id);

    boolean existsByNameIgnoreCaseAndActiveTrue(String name);

    boolean existsByNameIgnoreCaseAndActiveTrueAndIdNot(@NotBlank(message = "Lab name is required") @Size(max = 150, message = "Lab name cannot exceed 150 characters") String name, Long id);

    boolean existsByManagerId(Long managerId);

    boolean existsByManagerIdAndIdNot(Long managerId, Long labId);

    Optional<Lab> findByManagerId(Long managerId);
}
