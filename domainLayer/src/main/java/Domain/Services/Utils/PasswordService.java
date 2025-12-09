package Domain.Services.Utils;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordService {

    public static String hashPassword(String rawPassword) {
        return BCrypt.withDefaults().hashToString(12, rawPassword.toCharArray());
    }

    public static boolean verifyPassword(String rawPassword, String hashed) {
        return BCrypt.verifyer().verify(rawPassword.toCharArray(), hashed).verified;
    }
}

