import java.util.ArrayList;

public class GameManager {
    private ArrayList<User> users;
    private ArrayList<Monster> monsters;
    private ArrayList<Quest> quests;
    private int currentDay;

    public GameManager() {
        // TODO
    }

    public User login(String username, String password) {
        // TODO
        return null;
    }

    public void addWanderer(Wanderer wanderer) {
        this.users.add(wanderer);
    }

    public boolean isUsernameTaken(String username) {
        for (User user : users) {
            if (user.getName().equals(username)){
                return true;
            }
        }
        return false;
    }

    public int nextWandererId() { return 0; }

    public void addMonster(Monster monster) {
        this.monsters.add(monster);
    }

    public int nextMonsterId() { return 0; }

    public void addQuest(Quest quest) {
        this.quests.add(quest);
    }

    public int nextQuestId() { return 0; }

    public Quest findQuestById(String id) {
        for (Quest quest : quests) {
            if (quest.getId().equals(id)){
                return quest;
            }
        }
        return null;
    }

    public Monster findMonsterById(String id) {
        for (Monster monster : monsters) {
            if (monster.getMonsterId().equals(id)){
                return monster;
            }
        }
        return null;
    }

    public ArrayList<Quest> filterQuestByDifficulty(Difficulty difficulty) {
        // TODO
        return null;
    }

    public ArrayList<User> filterWandererByLevel(int min, int max) {
        // TODO
        return null;
    }

    public ArrayList<Quest> sortQuestByReward(boolean asc) {
        // TODO
        return null;
    }

    public ArrayList<Quest> sortQuestByDifficulty(boolean asc) {
        // TODO
        return null;
    }

    public ArrayList<User> sortWandererByName(boolean asc) {
        // TODO
        return null;
    }

    public ArrayList<User> sortWandererByLevel(boolean asc) {
        // TODO
        return null;
    }

    public void advanceDay() {
        this.currentDay += 1;
        for (User user : users) {
            if (user instanceof Wanderer) {
                Wanderer wanderer =((Wanderer)user);
                wanderer.setCurrentHp(wanderer.getMaxHp());
            }
        }
    }

    public int getCurrentDay() { return 0; }
    public ArrayList<User> getWanderers() { return null; }
    public ArrayList<Monster> getMonsters() { return null; }
    public ArrayList<Quest> getQuests() { return null; }
}