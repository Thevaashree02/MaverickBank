package com.hexaware.maverickbank.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "loan")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int loanId;

    private String loanType;
    private double interestRate;
    private int durationMonths;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<LoanApplication> loanApplications;
}
