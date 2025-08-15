package com.hexaware.maverickbank.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "branch")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int branchId;

    private String branchName;
    private String location;
    private String contactNumber;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
    private List<Account> accounts;
}
