# kakeibo-app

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

終了するときにデータが、`kakeibo-data.csv`に保存され、次に起動したときに読み込まれます。

`kakeibo-data.csv`がない場合、`kakeibo-app`内に新規作成されます。

`kakeibo-data.csv`はGit の管理対象外です。
