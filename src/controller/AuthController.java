package controller;

public class AuthController {
    public static boolean login(String user, String pass) {
        return user.equals("Admin") && pass.equals("Admin");
    }
}
