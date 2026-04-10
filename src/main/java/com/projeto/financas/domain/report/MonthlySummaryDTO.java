package com.projeto.financas.domain.report;

import java.math.BigDecimal;
import java.util.Map;

public record MonthlySummaryDTO(
        int year,
        int month,
        BigDecimal totalIncome,
        BigDecimal totalExpense,
        BigDecimal balance,
        Map<String, BigDecimal> expensesByCategory
) {}