import java.time.LocalDate;
import java.util.List;

public class Expense extends Entry {
    public static final List<String> CATEGORIES = List.of("食費", "日用品", "交通費", "住居費", "光熱費", "娯楽", "その他");

    public Expense(LocalDate date, int amount, String category, String memo) {
        super(date, amount, category, memo);
    }

    public Expense(int amount, String category, String memo) {
        this(LocalDate.now(), amount, category, memo);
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
