import java.time.LocalDate;
import java.util.List;

public class ConsoleUI {
    private final Ledger ledger = new Ledger();

    public void run() {
        IO.println("==== 家計簿アプリ ====");
        int menuNum = 0;
        do {
            displayMenu();
            menuNum = Integer.parseInt(IO.readln("メニュー > "));
            switch (menuNum) {
                case 1 -> {
                    String category = selectCategory(Income.CATEGORIES);
                    LocalDate date = inputDate();
                    int amount = Integer.parseInt(IO.readln("金額 > "));
                    String memo = IO.readln("メモ > ");
                    Income income = new Income(date, amount, category, memo);
                    ledger.addEntry(income);
                    IO.println("登録しました：" + income);
                }
                case 2 -> {
                    String category = selectCategory(Expense.CATEGORIES);
                    LocalDate date = inputDate();
                    int amount = Integer.parseInt(IO.readln("金額 > "));
                    String memo = IO.readln("メモ > ");
                    Expense expense = new Expense(date, amount, category, memo);
                    ledger.addEntry(expense);
                    IO.println("登録しました：" + expense);
                }
                case 3 -> {
                    List<Entry> entries = ledger.getEntries();
                    if (entries.isEmpty()) {
                        IO.println("登録されたデータがありません");
                    } else {
                        for (int i = 0; i < entries.size(); i++) {
                            IO.println((i + 1) + ". " + entries.get(i));
                        }
                        IO.println("----");
                        IO.println(String.format("残高：%,d円", ledger.getBalance()));
                    }
                }
                case 4 -> {
                    IO.println("未実装です");
                }
                case 5 -> {
                    IO.println("未実装です");
                }
                case 6 -> {
                    IO.println("未実装です");
                }
                case 0 -> {
                    IO.println("終了します");
                }
            }
        } while (menuNum != 0);
    }

    private void displayMenu() {
        IO.println("""

                1. 収入を登録  2. 支出を登録  3. 一覧
                4. 月別集計    5. カテゴリ別集計  6. 予算
                0. 終了""");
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
        return categories.get(Integer.parseInt(IO.readln("カテゴリ > ")) - 1);
    }

    private LocalDate inputDate() {
        String dateStr = IO.readln("日付（yyyy/MM/dd、空なら今日） > ");
        LocalDate date;
        if (dateStr == null || dateStr.isBlank()) {
            date = LocalDate.now();
        } else {
            date = LocalDate.parse(dateStr, Entry.DATE_FORMAT);
        }
        return date;
    }
}
