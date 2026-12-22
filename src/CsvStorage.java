import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 予算と収支明細をCSVファイルへ保存するストレージクラス。
 *
 * <p>
 * 扱うCSVファイルは以下の行構成とする（区切り文字はカンマ）。
 * <ul>
 * <li>1行目（予算）：種別,金額（例：{@code BUDGET,50000}）</li>
 * <li>2行目以降（収支明細）：種別,日付,金額,カテゴリ,メモ（例：{@code EXPENSE,2026-12-22,1200,食費,ランチ}）</li>
 * </ul>
 */
public class CsvStorage {
    private final String fileName;

    public CsvStorage(String fileName) {
        this.fileName = fileName;
    }

    public void save(Ledger ledger, Budget budget) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.fileName))) {
            writer.write("BUDGET," + budget.getMonthlyLimit());
            writer.newLine();

            for (Entry entry : ledger.getEntries()) {
                writer.write(toCsvRow(entry));
                writer.newLine();
            }
        }
    }

    private String toCsvRow(Entry entry) {
        String typeLabel = (entry instanceof Income) ? "INCOME" : "EXPENSE";
        return String.join(",",
                typeLabel,
                entry.getDate().toString(),
                String.valueOf(entry.getAmount()),
                entry.getCategory(),
                entry.getMemo());
    }
}
