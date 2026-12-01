package com.ilham.personal_finance_api.repository;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ilham.personal_finance_api.dto.KokuResearchRequest;

@Repository
public class KokuResearchRepository {

    private final JdbcTemplate jdbc;

    public KokuResearchRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public boolean existsByUserId(UUID userId) {
        return Boolean.TRUE.equals(jdbc.queryForObject(
            "SELECT EXISTS (SELECT 1 FROM koku_research WHERE user_id = ?)", Boolean.class, userId));
    }

    public void save(UUID userId, KokuResearchRequest request, BigDecimal balance, BigDecimal savings) {
        jdbc.update("""
            INSERT INTO koku_research (
                user_id, occupation_code, occupation_other_text, money_challenge_code,
                money_challenge_other_text, monthly_goal_code, monthly_goal_other_text,
                opening_balance, opening_savings
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            ON CONFLICT (user_id) DO UPDATE SET
                occupation_code = EXCLUDED.occupation_code,
                occupation_other_text = EXCLUDED.occupation_other_text,
                money_challenge_code = EXCLUDED.money_challenge_code,
                money_challenge_other_text = EXCLUDED.money_challenge_other_text,
                monthly_goal_code = EXCLUDED.monthly_goal_code,
                monthly_goal_other_text = EXCLUDED.monthly_goal_other_text,
                opening_balance = EXCLUDED.opening_balance,
                opening_savings = EXCLUDED.opening_savings
            """,
            userId, request.occupation().code(), request.occupation().otherText(),
            request.moneyChallenge().code(), request.moneyChallenge().otherText(),
            request.monthlyGoal().code(), request.monthlyGoal().otherText(), balance, savings);
    }
}
