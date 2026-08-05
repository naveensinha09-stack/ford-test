package com.interview.financeApi.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Entity
public class Agreement {
    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    private BigDecimal balance;
    public Float interestRate;

    public Agreement() {}

    public Agreement(Long id, User user, BigDecimal balance, Float interestRate) {
        this.id = id;
        this.user = user;
        this.balance = balance;
        this.interestRate = interestRate;
    }

}
