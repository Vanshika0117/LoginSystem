import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;
import java.util.HashMap;

public class LoginSystem {
    public static void main(String[] args) {
        HashMap<String, String> users = new HashMap<>();
        users.put("admin", hashPassword("secret123"));
        users.put("vanshika", hashPassword("codingRocks"));
        Scanner Sc = new Scanner(System.in);
        System.out.println("enter username");
        String username = Sc.nextLine();
        System.out.println("enter password");
        String password = Sc.nextLine();
        if (users.containsKey(username)) {
            if (users.get(username).equals(hashPassword(password))) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Invalid Password");

            }
        } else {
            System.out.println("User Not Found");
        }

    }

    private static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodeHash = digest.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodeHash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing failed", e);
        }
    }
}


