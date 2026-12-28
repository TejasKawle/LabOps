package com.LabOps.LabOps.lab.service;

import com.LabOps.LabOps.common.exception.DuplicateLabMembershipException;
import com.LabOps.LabOps.common.exception.ResourceNotFoundException;
import com.LabOps.LabOps.lab.dto.LabMemberResponseDTO;
import com.LabOps.LabOps.lab.dto.LabResponseDTO;
import com.LabOps.LabOps.lab.entity.Lab;
import com.LabOps.LabOps.lab.entity.LabMembership;
import com.LabOps.LabOps.lab.entity.LabMembershipId;
import com.LabOps.LabOps.lab.mapper.LabMapper;
import com.LabOps.LabOps.lab.repository.LabMembershipRepository;
import com.LabOps.LabOps.lab.repository.LabRepository;
import com.LabOps.LabOps.user.entity.User;
import com.LabOps.LabOps.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LabMembershipService {

    private final LabMembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final LabRepository labRepository;

    @Transactional
    public void assignUserToLab(Long userId, Long labId){

        validateLabOwnership(labId);

        User user = userRepository.findByIdAndActiveTrue(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));

        if (!user.getRole().equals("RESEARCHER")
                && !user.getRole().equals("TECHNICIAN")) {
            throw new AccessDeniedException(
                    "Only RESEARCHER and TECHNICIAN can be assigned as lab members"
            );
        }

        Lab lab= labRepository.findByIdAndActiveTrue(labId)
                .orElseThrow(()-> new ResourceNotFoundException("Active lab not found"));

        if(membershipRepository.existsByUserIdAndLabId(userId,labId)){
            throw new DuplicateLabMembershipException("User is already assign to this lab");
        }

        LabMembership membership = new LabMembership();

        membership.setId(new LabMembershipId(userId,labId));

        membership.setUser(user);
        membership.setLab(lab);
        membership.setAssignedAt(LocalDateTime.now());

        membershipRepository.save(membership);
    }

    public List<LabMemberResponseDTO> getUsersByLab(Long labId) {
        validateLabOwnership(labId);

        labRepository.findByIdAndActiveTrue(labId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Active lab not found"));

        return membershipRepository.findAllByLabId(labId)
                .stream()
                .map(LabMapper::toMemberResponseDTO)
                .toList();
    }
    public List<LabResponseDTO> getLabsByUser(Long userId) {

        if (!getCurrentUserId().equals(userId)) {
            throw new AccessDeniedException("You cannot access another user's labs");
        }
        return membershipRepository.findAllByUserId(userId)
                .stream()
                .map(membership -> LabMapper.toDto(membership.getLab()))
                .toList();
    }

    @Transactional
    public void removeUserFromLab(Long userId, Long labId) {
        validateLabOwnership(labId);
        if (!membershipRepository.existsByUserIdAndLabId(userId, labId)) {
            throw new ResourceNotFoundException("Lab membership not found");
        }

        membershipRepository.deleteByUserIdAndLabId(userId, labId);
    }

    private Long getCurrentUserId() {
        return Long.parseLong(
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName()
        );
    }

    private void validateLabOwnership(Long labId) {

        var authentication = SecurityContextHolder.getContext()
                .getAuthentication();

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return;
        }

        Long managerId = getCurrentUserId();

        Lab lab = labRepository.findByManagerId(managerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Managed lab not found"));

        if (!lab.getId().equals(labId)) {
            throw new AccessDeniedException(
                    "You cannot access another lab"
            );
        }
    }


}
