import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputHelper {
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

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            String strNum = IO.readln(prompt);
            try {
                return parseInt(strNum, min, max);
            } catch (InvalidInputException e) {
                IO.println(e.getMessage());
            }
        }
    }

    public static int readInt(String prompt) {
        return readInt(prompt, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static LocalDate parseDate(String strDate) throws InvalidInputException {
        LocalDate date;
        if (strDate == null || strDate.isBlank()) {
            date = LocalDate.now();
        } else {
            try {
                date = LocalDate.parse(strDate, Entry.DATE_FORMAT);
            } catch (DateTimeParseException e) {
                throw new InvalidInputException("yyyy/MM/dd 形式の日付を入力してください");
            }
        }
        return date;
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            String strDate = IO.readln(prompt);
            try {
                return parseDate(strDate);
            } catch (InvalidInputException e) {
                IO.println(e.getMessage());
            }
        }
    }

    public static boolean confirm(String prompt) {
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
}
