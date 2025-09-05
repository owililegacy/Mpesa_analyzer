package com.mpesa.analyzer.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "mpesa_transactions")
public class MpesaTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    private User user;
    
    private String transactionId;
    private LocalDateTime transactionTime;
    private BigDecimal amount;
    private String transactionType;
    private String partyA;
    private String partyB;
    private String accountReference;
    private String status;
    private BigDecimal balance;
}