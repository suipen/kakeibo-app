package kakeibo.model;

public class Budget {
    private int monthlyLimit;

    public int getMonthlyLimit() {
        return this.monthlyLimit;
    }

    public void setMonthlyLimit(int monthlyLimit) {
        if (monthlyLimit < 0) {
            throw new IllegalArgumentException("月の予算には0以上の数値を入力してください");
        }

        this.monthlyLimit = monthlyLimit;
    }

    public boolean isSet() {
        return monthlyLimit != 0;
    }
}
