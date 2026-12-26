package kakeibo.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Entry)) {
            return false;
        }

        Entry e = (Entry) o;

        if (!this.date.equals(e.getDate()) || this.amount != e.getAmount() || !this.category.equals(e.getCategory())
                || !this.memo.equals(e.getMemo()) || !this.getTypeLabel().equals(e.getTypeLabel())) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.amount, this.category, this.memo, this.getTypeLabel());
    }
}
