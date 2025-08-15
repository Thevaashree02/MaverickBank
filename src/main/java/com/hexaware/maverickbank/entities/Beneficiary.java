package com.hexaware.maverickbank.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "beneficiary")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int beneficiaryId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String name;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
}
