public class ConsoleUI {
    public void run() {
        IO.println("==== 家計簿アプリ ====");
        int menuNum = 0;
        do {
            displayMenu();
            menuNum = Integer.parseInt(IO.readln("メニュー > "));
            switch (menuNum) {
                case 1 -> {
                    IO.println("未実装です");
                }
                case 2 -> {
                    IO.println("未実装です");
                }
                case 3 -> {
                    IO.println("未実装です");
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
}
