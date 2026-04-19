public abstract class User {
    private String name;
    private String username;
    private String password;

    public User(String name, String username, String password) {
        // TODO
    }

    public abstract String getWelcomeMessage();

    public boolean authenticate(String username, String password) {
        // TODO
        return false;
    }

    public String getName() {
        // TODO
        return null;
    }

    public String getUsername() {
        // TODO
        return null;
    }

    @Override
    public String toString() {
        // TODO
        return null;
    }
}