package kakeibo.model;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class Ledger {
    private final List<Entry> entries = new ArrayList<>();

    public void addEntry(Entry entry) {
        entries.add(entry);
    }

    public List<Entry> getEntries() {
        return new ArrayList<>(this.entries);
    }

    public int getBalance() {
        int balance = 0;
        for (Entry entry : this.entries) {
            balance += entry.getSignedAmount();
        }
        return balance;
    }

    public int getExpenseTotal(YearMonth target) {
        int expenseTotal = 0;
        for (Entry entry : this.entries) {
            if (!(entry instanceof Expense) || !YearMonth.from(entry.getDate()).equals(target)) {
                continue;
            }
            expenseTotal += entry.getAmount();
        }
        return expenseTotal;
    }
}
