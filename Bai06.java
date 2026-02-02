package Session07;

import java.util.ArrayList;

public class Bai06 {

    static class User {
        public final int id;
        public String username;
        public String password;
        public User(int id, String username, String password) {
            this.id = id;
            this.username = username;
            this.password = password;
        }
        public String toString() {
            return "User[id=" + id + ", name=" + username + "]";
        }
    }
    static class UserManager {
        public static ArrayList<User> users = new ArrayList<>();
        public static void addUser(User u) {
            users.add(u);
        }
        public static boolean checkLogin(String username, String password) {
            for (User u : users) {
                if (u.username.equals(username) && u.password.equals(password)) {
                    return true;
                }
            }
            return false;
        }
    }
    public static void main(String[] args) {
        UserManager.addUser(new User(1, "dev_a", "123456"));
        UserManager.addUser(new User(2, "dev_b", "abcdef"));
        UserManager.addUser(new User(3, "dev_c", "654321"));
        System.out.println(UserManager.users);
        System.out.println(UserManager.checkLogin("dev_a", "123456"));
        System.out.println(UserManager.checkLogin("dev_b", "sai_pass"));
    }
}
