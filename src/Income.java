import java.time.LocalDate;
import java.util.List;

public class Income extends Entry {
    public static final List<String> CATEGORIES = List.of("給与", "賞与", "副業", "その他");

    public Income(LocalDate date, int amount, String category, String memo) {
        super(date, amount, category, memo);
    }

    public Income(int amount, String category, String memo) {
        this(LocalDate.now(), amount, category, memo);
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
