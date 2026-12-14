import java.time.LocalDate;

public class Income extends Entry {
    public Income(LocalDate date, int amount, String category, String memo) {
        super(date, amount, category, memo);
    }

    @Override
    public String getTypeLabel() {
        return "収入";
    }

    @Override
    public int getSignedAmount() {
        return super.getAmount();
    }
}
