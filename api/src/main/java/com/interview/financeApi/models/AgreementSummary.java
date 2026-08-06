package com.interview.financeApi.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;


public record AgreementSummary
     (int totalAgreements,
     BigDecimal totalBalance,
     BigDecimal averageInterestRate){}

