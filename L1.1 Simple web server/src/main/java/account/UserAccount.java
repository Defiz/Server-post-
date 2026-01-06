package account;

import java.util.HashMap;
import java.util.Map;

public class UserAccount {

    private static final Map<String, String> users = new HashMap();

    public static void addUser(String login, String password) {
        users.putIfAbsent(login, password);
    }

    public static boolean checkUser(String login, String password) {
        return password.equals(users.get(login));
    }

    public static boolean checkLogin(String login) {
        return users.containsKey(login);
    }

}
