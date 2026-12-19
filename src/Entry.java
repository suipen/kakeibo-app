import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public abstract class Entry {
    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("uuuu/MM/dd")
            .withResolverStyle(ResolverStyle.STRICT);

    private final LocalDate date;
    private final int amount;
    private final String category;
    private final String memo;

    public Entry(LocalDate date, int amount, String category, String memo) {
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.memo = memo;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public int getAmount() {
        return this.amount;
    }

    public String getCategory() {
        return this.category;
    }

    public String getMemo() {
        return this.memo;
    }

    public abstract String getTypeLabel();

    public abstract int getSignedAmount();

    @Override
    public String toString() {
        return String.format("%s %s %s %,d円 %s", getDate().format(DATE_FORMAT), getTypeLabel(), getCategory(),
                getSignedAmount(), getMemo());
    }
}
