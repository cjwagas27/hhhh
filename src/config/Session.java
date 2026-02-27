package config;

public class Session {
    private static String username;
    private static String role;

    public static void setSession(String u, String r) {
        username = u;
        role = r;
    }

    public static String getUsername() {
        return username;
    }

    public static String getRole() {
        return role;
    }
    
    public static void clearSession() {
        username = null;
        role = null;
    }
    
    public static boolean isLoggedIn() {
        return username != null && role != null;
    }
}