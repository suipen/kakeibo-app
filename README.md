# kakeibo-app

![Java](https://img.shields.io/badge/java-25-orange)

収入・支出と予算を管理する、家計簿のコンソールアプリです。

キーボードからメニューを選んで、収支の登録・一覧確認、予算登録、月別・カテゴリ別合計の確認ができます。

Javaの練習として作成しました。

## 機能

- 収入・支出の登録と一覧
- 月別・カテゴリ別の集計
- 予算の設定と超過チェック
- 収支データのファイル保存・読み込み
- 不正な入力のチェックと再入力

## 動作環境

- Java 25 以降
- Windows 11 で動作確認済み

## 実行方法

1. リポジトリをクローンします
    ```bash
    git clone https://github.com/suipen/kakeibo-app.git
    cd kakeibo-app
    ```
2. アプリを起動します
    ```bash
    java src/Main.java
    ```

終了するときにデータが`kakeibo-data.csv`に保存され、次に起動したときに読み込まれます。

`kakeibo-data.csv`がない場合、`kakeibo-app`内に新規作成されます。

`kakeibo-data.csv`はGit の管理対象外です。

## フォルダ構成

```text
kakeibo-app/
├─README.md
├─.gitignore
└─src/
    ├─Main.java
    └─kakeibo
        ├─model
        │      Budget.java
        │      Entry.java
        │      Expense.java
        │      Income.java
        │      Ledger.java
        │
        ├─service
        │      BudgetChecker.java
        │      CategorySummary.java
        │      CsvStorage.java
        │      LoadResult.java
        │      MonthlySummary.java
        │      Summary.java
        │
        ├─ui
        │      ConsoleUI.java
        │
        └─util
                InputParser.java
                InvalidInputException.java
```

| パッケージ                     | 役割                                                   |
| ------------------------------ | ------------------------------------------------------ |
| [model](src/kakeibo/model)     | 収支や予算など、アプリが扱うデータ                     |
| [service](src/kakeibo/service) | 集計、予算のチェック、ファイルの保存と読込             |
| [ui](src/kakeibo/ui)           | コンソール画面への表示とキーボードからの入力の受取     |
| [util](src/kakeibo/util)       | 文字列を数値や日付に変換する、ui と service の共通部品 |

起動するクラスは [Main.java](src/Main.java) です。

## 設計

パッケージの依存関係（矢印は「使う」向き）
```mermaid
flowchart LR
    Main --> ui
    ui --> service
    ui --> model
    ui --> util
    service --> model
    service --> util
```
