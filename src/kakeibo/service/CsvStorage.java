package kakeibo.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import kakeibo.model.Budget;
import kakeibo.model.Entry;
import kakeibo.model.Expense;
import kakeibo.model.Income;
import kakeibo.model.Ledger;
import kakeibo.util.InputParser;
import kakeibo.util.InvalidInputException;

/**
 * 予算と収支明細をCSV ファイルへの保存と、CSV ファイルからの読み込みを行うストレージクラス。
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

    /**
     * CSVファイルから予算と収支明細を読み込み、引数の家計簿と予算に追加する。
     *
     * <p>
     * 形式が正しくない行は読み飛ばし、残りの行の読み込みを続ける。
     * 予算の行が正しくない場合、予算は変更しない。
     *
     * @param ledger 読み込んだ収支明細を追加する家計簿
     * @param budget 読み込んだ予算を設定する予算
     * @return 読み込めた件数と、読み飛ばした行数
     * @throws FileNotFoundException ファイルが存在しない場合（初回起動時など）
     * @throws IOException           それ以外の理由で読み込みに失敗した場合
     */
    public LoadResult read(Ledger ledger, Budget budget) throws IOException {
        int loadedCount = 0;
        int skippedCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(this.fileName))) {
            String firstLine = reader.readLine();
            if (firstLine == null) {
                return new LoadResult(0, 0);
            }

            try {
                budget.setMonthlyLimit(parseBudget(firstLine));
            } catch (InvalidInputException e) {
                skippedCount++;
            }

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                try {
                    ledger.addEntry(parseEntry(line));
                    loadedCount++;
                } catch (InvalidInputException | DateTimeParseException e) {
                    skippedCount++;
                }
            }
        }

        return new LoadResult(loadedCount, skippedCount);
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

    private int parseBudget(String csvRow) throws InvalidInputException {
        String[] parts = csvRow.split(",");
        if (parts.length != 2 || !parts[0].equals("BUDGET")) {
            throw new InvalidInputException("予算の行の形式が正しくありません");
        }
        return InputParser.parseInt(parts[1], 0, Integer.MAX_VALUE);
    }

    private Entry parseEntry(String csvRow) throws InvalidInputException, DateTimeParseException {
        String[] parts = csvRow.split(",", -1);
        String typeLabel = parts[0];
        boolean isIncome = typeLabel.equals("INCOME");
        if (parts.length != 5 || !(isIncome || typeLabel.equals("EXPENSE"))) {
            throw new InvalidInputException("収支の行の形式が正しくありません");
        }

        LocalDate date = LocalDate.parse(parts[1]);
        int amount = InputParser.parseInt(parts[2], 1, Integer.MAX_VALUE);
        String category = parts[3];
        List<String> categories = isIncome ? Income.CATEGORIES : Expense.CATEGORIES;
        if (!categories.contains(category)) {
            throw new InvalidInputException("カテゴリーが一覧にありません");
        }
        String memo = parts[4];
        return isIncome ? new Income(date, amount, category, memo)
                : new Expense(date, amount, category, memo);
    }
}
