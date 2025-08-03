public class Main {
    public static void main(String[] args) {
        String a = "?";
        String[] notAvailableSymbols = {"<", "(", "[", "{", "\'", "^", "-", "=",
                "$", "!", "|", "]", "}", ")", "?", "*", "+", ".", ">"};
        for (int i = 0; i < a.length(); i++ ) {
            for (int b = 0; b < notAvailableSymbols.length; b++) {
                if (a.substring(i).equals(notAvailableSymbols[b])) {
                    throw new WrongSymbolsException();
                }
            }
        }
        System.out.println(a);

    }

    public static void dataToEnter (String login, String password, String confirmPassword) {
        String[] notAvailableSymbols = {"<", "(", "[", "{", "\'", "^", "-", "=",
                "$", "!", "|", "]", "}", ")", "?", "*", "+", ".", ">"};

    }
}