package kakeibo.service;

import java.time.YearMonth;

import kakeibo.model.Budget;
import kakeibo.model.Ledger;

public class BudgetChecker {
    private static final double BUDGET_WARNING_THRESHOLD = 80.0;

    public static String getBudgetSummary(Budget budget, Ledger ledger, YearMonth target) {
        if (!budget.isSet()) {
            return "予算は未設定です";
        }

        int monthlyLimit = budget.getMonthlyLimit();
        int monthlyTotal = ledger.getExpenseTotal(target);
        double rawPercent = (double) monthlyTotal / monthlyLimit * 100;
        int percent = (int) rawPercent;

        String budgetSummary = String.format("%s の支出 %,d円 / 予算 %,d円（%d%%）...",
                target.format(MonthlySummary.YEAR_MONTH_FORMAT),
                monthlyTotal,
                monthlyLimit,
                percent);

        String statusMessage;
        if (monthlyTotal > monthlyLimit) {
            statusMessage = String.format("警告：%,d円オーバー", monthlyTotal - monthlyLimit);
        } else {
            String status = rawPercent >= BUDGET_WARNING_THRESHOLD ? "注意：残り" : "残り";
            statusMessage = String.format("%s %,d円", status, monthlyLimit - monthlyTotal);
        }

        return budgetSummary + statusMessage;
    }
}
