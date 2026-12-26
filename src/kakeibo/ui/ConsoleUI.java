package kakeibo.ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import kakeibo.model.Budget;
import kakeibo.model.Entry;
import kakeibo.model.Expense;
import kakeibo.model.Income;
import kakeibo.model.Ledger;
import kakeibo.service.BudgetChecker;
import kakeibo.service.CategorySummary;
import kakeibo.service.CsvStorage;
import kakeibo.service.LoadResult;
import kakeibo.service.MonthlySummary;
import kakeibo.service.Summary;
import kakeibo.util.InputParser;
import kakeibo.util.InvalidInputException;

public class ConsoleUI {
    private static final String NO_DATA_MSG = "登録されたデータがありません";
    private static final String DUPLICATE_CONFIRM_MSG = "既に同じ内容が登録されています。登録しますか（y / n）？";
    private static final String FILENAME = "kakeibo-data.csv";

    private final Ledger ledger = new Ledger();
    private final Budget budget = new Budget();
    private final CsvStorage csvStorage = new CsvStorage(FILENAME);

    public void run() {
        IO.println("==== 家計簿アプリ ====");
        int menuNum = 0;
        boolean isEnd = false;

        if (!loadData()) {
            if (confirm("保存すると、元のファイルの内容は上書きされます。\nファイルを修正するため、保存せずに終了しますか（y / n）？")) {
                isEnd = true;
            }
        }

        while (!isEnd) {
            displayMenu();
            menuNum = readInt("メニュー > ", 0, 6);
            switch (menuNum) {
                case 1 -> {
                    registerEntry(true);
                }
                case 2 -> {
                    registerEntry(false);
                }
                case 3 -> {
                    List<Entry> entries = ledger.getEntries();
                    if (entries.isEmpty()) {
                        IO.println(NO_DATA_MSG);
                    } else {
                        for (int i = 0; i < entries.size(); i++) {
                            IO.println((i + 1) + ". " + entries.get(i));
                        }
                        IO.println("----");
                        IO.println(String.format("残高：%,d円", ledger.getBalance()));
                    }
                }
                case 4 -> {
                    displaySummary(new MonthlySummary());
                }
                case 5 -> {
                    displaySummary(new CategorySummary());
                }
                case 6 -> {
                    IO.println(BudgetChecker.getBudgetSummary(budget, ledger, YearMonth.now()));
                    if (!confirm("予算を変更しますか（y / n）？")) {
                        break;
                    }
                    budget.setMonthlyLimit(readInt("新しい予算（0 で未設定に戻す） > ", 0, Integer.MAX_VALUE));
                    IO.println(String.format("予算を %,d円 にしました", budget.getMonthlyLimit()));
                }
                case 0 -> {
                    try {
                        csvStorage.save(ledger, budget);
                        IO.println("保存しました");
                        isEnd = true;
                    } catch (IOException e) {
                        if (confirm("ファイルの保存に失敗しました。保存せずに終了しますか（y / n）？")) {
                            isEnd = true;
                        }
                    }
                }
            }
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            String strNum = IO.readln(prompt);
            try {
                return InputParser.parseInt(strNum, min, max);
            } catch (InvalidInputException e) {
                IO.println(e.getMessage());
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            String strDate = IO.readln(prompt);
            try {
                if (strDate == null || strDate.isBlank()) {
                    return LocalDate.now();
                } else {
                    return InputParser.parseDate(strDate, Entry.DATE_FORMAT);
                }
            } catch (InvalidInputException e) {
                IO.println(e.getMessage());
            }
        }
    }

    private boolean confirm(String prompt) {
        while (true) {
            String answer = IO.readln(prompt);
            if (answer.equals("y")) {
                return true;
            } else if (answer.equals("n")) {
                return false;
            } else {
                IO.println("y または n を入力してください");
            }
        }
    }

    /**
     * 保存データを読み込み、結果を表示する。
     *
     * @return 問題なく読み込めた、または初回起動なら true
     */
    private boolean loadData() {
        IO.readln("DEBUG: 読込開始");
        try {
            LoadResult result = csvStorage.read(ledger, budget);
            IO.println(result.loadedCount() + " 件読み込みました");
            if (result.skippedCount() > 0) {
                IO.println(result.skippedCount() + " 行は読み込めなかったので飛ばしました");
                return false;
            }
        } catch (FileNotFoundException e) {
            IO.println("保存データがありません。新しく始めます");
        } catch (IOException e) {
            IO.println("読み込みに失敗しました");
            return false;
        }
        return true;
    }

    private void displayMenu() {
        IO.println("""

                1. 収入を登録  2. 支出を登録  3. 一覧
                4. 月別集計    5. カテゴリ別集計  6. 予算
                0. 保存して終了""");
    }

    private void registerEntry(boolean isIncome) {
        String category = selectCategory(isIncome ? Income.CATEGORIES : Expense.CATEGORIES);
        LocalDate date = readDate("日付（yyyy/MM/dd、空なら今日） > ");
        int amount = readInt("金額 > ", 1, Integer.MAX_VALUE);
        String memo = IO.readln("メモ > ");
        if (memo != null) {
            memo = memo.replace(",", "、"); // ","で入力されるとCSVが壊れるので"、"に置換する
        }
        Entry entry = isIncome ? new Income(date, amount, category, memo) : new Expense(date, amount, category, memo);
        if (ledger.getEntries().contains(entry)) {
            if (!confirm(DUPLICATE_CONFIRM_MSG)) {
                return;
            }
        }
        ledger.addEntry(entry);
        IO.println("登録しました：" + entry);
        if (!isIncome) {
            IO.println(BudgetChecker.getBudgetSummary(budget, ledger, YearMonth.from(date)));
        }
    }

    private String selectCategory(List<String> categories) {
        for (int i = 0; i < categories.size(); i++) {
            IO.print((i + 1) + ". " + categories.get(i));
            if (i < categories.size() - 1) {
                IO.print(" ");
            } else {
                IO.println();
            }
        }
        int selectedNum = readInt("カテゴリ > ", 1, categories.size());
        return categories.get(selectedNum - 1);
    }

    private void displaySummary(Summary summary) {
        List<Entry> entries = ledger.getEntries();
        Map<String, Integer> summaryMap = summary.summarize(entries);
        if (summaryMap.isEmpty()) {
            IO.println(NO_DATA_MSG);
        } else {
            IO.println(summary.getTitle());
            Set<String> sortedKeys = new TreeSet<>(summaryMap.keySet());
            for (String key : sortedKeys) {
                IO.println(key + "：" + String.format("%,d円", summaryMap.get(key)));
            }
        }
    }
}
