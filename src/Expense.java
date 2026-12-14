import java.time.LocalDate;

public class Expense extends Entry {
    public Expense(LocalDate date, int amount, String category, String memo) {
        super(date, amount, category, memo);
    }

    @Override
    public String getTypeLabel() {
        return "支出";
    }

    @Override
    public int getSignedAmount() {
        return super.getAmount() * -1;
    }
}
