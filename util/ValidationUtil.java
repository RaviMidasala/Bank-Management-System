package  util;

public class ValidationUtil {
    public static boolean isValidAccountNumber(
            String accNo) {

        return accNo.matches("\\d{6}");
    }

    public static boolean isValidPin(int pin) {

        return String.valueOf(pin).matches("\\d{4}");
    }
                
}
