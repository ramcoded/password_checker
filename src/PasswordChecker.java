public class PasswordChecker {
    public static String evaluateStrength(Password password) {
        int score = 0;
        if (password.length() >= 8) score++;
        if (password.hasUppercase()) score++;
        if (password.hasLowercase()) score++;
        if (password.hasDigit()) score++;
        if (password.hasSymbol()) score++;

        if (score <= 2) return "Weak";
        else if (score <= 4) return "Moderate";
        else return "Strong";
    }

    public static double estimateCrackTimeDays(Password password) {
        int charsetSize = password.getCharsetSize();
        double totalCombos = Math.pow(charsetSize, password.length());
        double guessesPerSecond = 1e10;
        double seconds = totalCombos / guessesPerSecond;
        return seconds / 86400;
    }
}
