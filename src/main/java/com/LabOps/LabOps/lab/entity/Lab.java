package com.LabOps.LabOps.lab.entity;


import com.LabOps.LabOps.user.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "labs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "lab name is required")
    private String name;
    @NotBlank(message = "lab location is required")
    private String location;

    @NotNull(message = "lab capacity is required")
    @Min(value = 1, message = "capacity must be atleast 1")
    private Integer capacity; // max no of people the lab can contain

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private User manager;

    private Boolean active;

    public boolean isActive() {
        return active;
    }
}
