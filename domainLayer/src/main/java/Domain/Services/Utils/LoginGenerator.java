package Domain.Services.Utils;

public class LoginGenerator {

    public static String generateBasePrefix(String lastName) {
        String cleaned = lastName.trim().toLowerCase();

        if (cleaned.length() >= 3) {
            return cleaned.substring(0, 3);
        }

        return (cleaned + "___").substring(0, 3);
    }

}