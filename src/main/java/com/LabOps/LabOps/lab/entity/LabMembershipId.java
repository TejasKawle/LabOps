package com.LabOps.LabOps.lab.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
public class LabMembershipId implements Serializable {

    private Long userId;

    private Long labId;


}
