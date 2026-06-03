package config;

import models.User;

public class CurrentSession {

    private static User currentUser;

    public static void setUser(User user) {
        currentUser = user;
    }

    public static User getUser() {
        return currentUser;
    }

    public static void clearSession() {
        currentUser = null;
    }
}
