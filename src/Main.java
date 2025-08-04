import myException.WrongLoginException;
import myException.WrongPasswordException;

public class Main {
    public static void main(String[] args) {
        enterLoginAndPassword("ivan", "12345", "12345");
    }

    public static void enterLoginAndPassword(String login, String password, String confirmPassword) {
        String[] notAvailableSymbols = {"<", "(", "[", "{", "\'", "^", "-", "=",
                "$", "!", "|", "]", "}", ")", "?", "*", "+", ".", ">", " ",
                "а", "б", "в", "г", "д", "е", "ё", "ж", "з", "и", "й", "к",
                "л", "м", "н", "о", "п", "р", "с", "т", "у", "ф", "х", "ц",
                "ч", "ш", "щ", "ъ", "ы", "ь", "э", "ю", "я",
                "А", "Б", "В", "Г", "Д", "Е", "Ё", "Ж", "З", "И", "Й", "К",
                "Л", "М", "Н", "О", "П", "Р", "С", "Т", "У", "Ф", "Х", "Ц",
                "Ч", "Ш", "Щ", "Ъ", "Ы", "Ь", "Э", "Ю", "Я"};
        try {
            checkLogin(login, notAvailableSymbols);
            checkPassword(password, confirmPassword, notAvailableSymbols);
            System.out.println(login + " " + password);
        } catch (WrongLoginException loginException) {
            System.out.println("ошибки в логине");
        } catch (WrongPasswordException passwordException) {
            System.out.println("ошибки в пароле");
        }
    }

    public static boolean checkLengthAndSymbols(String request, String[] symbols) {
        if (request.length() > 20) {
            return false;
        } else {
            for (int i = 0; i < request.length(); i++) {
                checkFor(request, i ,symbols);
            }
        }
        return true;
    }

    public static boolean checkFor(String request, int i, String[] symbols) {
        for (String symbol : symbols) {
            if (request.substring(i, i + 1).equals(symbol)) {
                return false;
            }
        }
        return true;
    }

    public static void checkLogin(String login, String[] symbols) {
        if (!checkLengthAndSymbols(login, symbols)) {
            throw new WrongLoginException("логин состоит из более 20 симловов или имеет недопустимые символы");
        }
    }

    public static void checkPassword(String password, String confirmPassword, String[] symbols) {
        if (!checkLengthAndSymbols(password, symbols)) {
            throw new WrongPasswordException("пароль состоит из более 20 симловов, имеет недопустимые символы");
        }
        if (!password.equals(confirmPassword)) {
            throw new WrongPasswordException("пароли не совпадают");
        }
    }
}