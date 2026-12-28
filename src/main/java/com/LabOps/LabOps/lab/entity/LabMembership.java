package com.LabOps.LabOps.lab.entity;

import com.LabOps.LabOps.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "lab_membership")
@Getter
@Setter
@NoArgsConstructor
public class LabMembership {

    @EmbeddedId
    private LabMembershipId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("labId")
    @JoinColumn(name = "lab_id")
    private Lab lab;

    @Column(name = "assigned_at", nullable = false, updatable = false)
    private LocalDateTime assignedAt;
}
