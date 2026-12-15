import java.util.ArrayList;

public class Ledger {
    private ArrayList<Entry> entries = new ArrayList<>();

    public void addEntry(Entry entry) {
        entries.add(entry);
    }

    public ArrayList<Entry> getEntries() {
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
