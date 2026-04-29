package main.BurhanQuest;
public class Admin extends User {

    public Admin() {
        super("Burhan", "burhan", "burunghantu123");
    }

    @Override
    public String getWelcomeMessage() {
        return "Login berhasil! selamat datang, "+super.getName()+".";
    }

    @Override
    public String toString() {
        // TODO
        return null;
    }

    //TODO
    @Override
    public String getActorName() {
        return "Admin: " + super.getUsername();
    }
}