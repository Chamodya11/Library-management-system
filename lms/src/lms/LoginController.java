/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms;

public class LoginController {
    public LoginController(LoginView view) {
        // No special initialization required here for now
    }

    public static boolean authenticateUser(String username, String password, String role) {
        // Static credentials for demonstration
        if (role.equals("admin")) {
            return username.equals("admin") && password.equals("admin");
        } else if (role.equals("member")) {
            return username.equals("member") && password.equals("member");
        }
        return false;
    }
}
