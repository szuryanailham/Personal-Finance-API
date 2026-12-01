package com.ilham.personal_finance_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record KokuResearchRequest(
    @NotNull @Valid Choice occupation,
    @NotNull @Valid Choice moneyChallenge,
    @NotNull @Valid Choice monthlyGoal,
    @NotNull @Valid FinancialSetupRequest openingBalances
) {
    public record Choice(
        @NotBlank @Size(max = 100) String code,
        @Size(max = 1000) String otherText
    ) {}
}
