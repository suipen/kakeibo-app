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
}
