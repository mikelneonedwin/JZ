package com.jz.auth;

public class Session {

    private static String loggedInEmail;

    public static String getEmail() {
        return loggedInEmail;
    }

    public static void setEmail(String email) {
        loggedInEmail = email;
    }

    public static void logout() {
        loggedInEmail = null;
    }
}
