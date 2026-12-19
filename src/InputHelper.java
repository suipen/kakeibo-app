public class InputHelper {
    public static int parseInt(String strNum) throws InvalidInputException {
        try {
            return Integer.parseInt(strNum);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("数字を入力してください");
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            String strNum = IO.readln(prompt);
            try {
                int num = parseInt(strNum);
                if (num < min || num > max) {
                    throw new InvalidInputException(min + "以上" + max + "以下の数字を入力してください");
                }
                return num;
            } catch (InvalidInputException e) {
                IO.println(e.getMessage());
            }
        }
    }

    public static int readInt(String prompt) {
        return readInt(prompt, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
