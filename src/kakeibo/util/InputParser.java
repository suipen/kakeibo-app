package kakeibo.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InputParser {
    public static int parseInt(String strNum) throws InvalidInputException {
        try {
            return Integer.parseInt(strNum);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("数字を入力してください");
        }
    }

    public static int parseInt(String strNum, int min, int max) throws InvalidInputException {
        int num = parseInt(strNum);
        if (num < min || num > max) {
            throw new InvalidInputException(min + "以上" + max + "以下の数字を入力してください");
        }
        return num;
    }

    public static LocalDate parseDate(String strDate, DateTimeFormatter formatter) throws InvalidInputException {
        try {
            return LocalDate.parse(strDate, formatter);
        } catch (DateTimeParseException e) {
            throw new InvalidInputException("日付の形式が正しくありません");
        }
    }
}
