package com.LabOps.LabOps.lab.repository;

import com.LabOps.LabOps.lab.entity.LabMembership;
import com.LabOps.LabOps.lab.entity.LabMembershipId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabMembershipRepository extends JpaRepository<LabMembership, LabMembershipId> {
    boolean existsByUserIdAndLabId(Long userId, Long labId);

    List<LabMembership> findAllByLabId(Long labId);
    List<LabMembership> findAllByUserId(Long userId);

    void deleteByUserIdAndLabId(Long userId, Long labId);
}
