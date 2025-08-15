package com.hexaware.maverickbank.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "employee")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;

    private String name;
    private String department;
    private String designation;
    private double salary;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private UserAccount userAccount;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<LoanApplication> loanApplications;
}
