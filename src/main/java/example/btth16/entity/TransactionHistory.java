package example.btth16.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class TransactionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;
    @ManyToOne
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
}