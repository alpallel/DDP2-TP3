package main.BurhanQuest;
import java.util.ArrayList;

public class GameManager {
    private ArrayList<User> users;
    private ArrayList<Monster> monsters;
    private ArrayList<Quest> quests;
    private int currentDay;

    public GameManager() {
        this.users = new ArrayList<>();
        this.monsters = new ArrayList<>();
        this.quests = new ArrayList<>();
        this.currentDay = 1;
        
        this.users.add(new Admin());
    }

    public User login(String username, String password) {
        for (User user : users) {
            if (user.authenticate(username, password)){
                return user;
            }
        }
        return null;
    }

    public void addWanderer(Wanderer wanderer) throws DuplicateWandererException {
        if (this.isUsernameTaken(wanderer.getUsername())) {
            throw new DuplicateWandererException("Username sudah digunakan!");
        }
        this.users.add(wanderer);
    }

    public boolean isUsernameTaken(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }

    public int nextWandererId() { return users.size(); }

    public void addMonster(Monster monster) {
        this.monsters.add(monster);
    }

    public int nextMonsterId() { return monsters.size() + 1; }

    public void addQuest(Quest quest) {
        this.quests.add(quest);
    }

    public int nextQuestId() { return quests.size() + 1; }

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
        ArrayList<Quest> filteredQuests = new ArrayList<>();
        for (Quest quest : quests) {
            if (quest.getDifficulty() == difficulty) {
                filteredQuests.add(quest);
            }
        }

        return filteredQuests;
    }

    public ArrayList<User> filterWandererByLevel(int min, int max) {
        ArrayList<User> filteredWanderers = new ArrayList<>();
        ArrayList <User> wanderers = getWanderers();
        for (User wanderer : wanderers) {
            if (((Wanderer) wanderer).getLevel() >= min && ((Wanderer) wanderer).getLevel() <= max) {
                filteredWanderers.add(wanderer);
            }
        }
            
        return filteredWanderers;
    }

    public ArrayList<Quest> sortQuestByReward(boolean asc) {
        ArrayList<Quest> sortedQuests = new ArrayList<>();
        sortedQuests.addAll(quests);

        for (int i = 0; i < sortedQuests.size(); i++) {
            if (asc) {
                for (int j = i + 1; j < sortedQuests.size(); j++) {
                    if (sortedQuests.get(i).getExpReward() > sortedQuests.get(j).getExpReward()) {
                        Quest temp = sortedQuests.get(i);
                        sortedQuests.set(i, sortedQuests.get(j));
                        sortedQuests.set(j, temp);
                    }
                }
            } else {
                for (int j = i + 1; j < sortedQuests.size(); j++) {
                    if (sortedQuests.get(i).getExpReward() < sortedQuests.get(j).getExpReward()) {
                        Quest temp = sortedQuests.get(i);
                        sortedQuests.set(i, sortedQuests.get(j));
                        sortedQuests.set(j, temp);
                    }
                }
            }
        }

        return sortedQuests;
    }

    public ArrayList<Quest> sortQuestByDifficulty(boolean asc) {
        ArrayList<Quest> sortedQuests = new ArrayList<>();
        sortedQuests.addAll(quests);

        if (asc) {
            for (int i = 0; i < sortedQuests.size(); i++) {
                for (int j = i + 1; j < sortedQuests.size(); j++) {
                    if (sortedQuests.get(i).getMinLevel() > sortedQuests.get(j).getMinLevel()) {
                        Quest temp = sortedQuests.get(i);
                        sortedQuests.set(i, sortedQuests.get(j));
                        sortedQuests.set(j, temp);
                    }
                }
            }
        } else {
            for (int i = 0; i < sortedQuests.size(); i++) {
                for (int j = i + 1; j < sortedQuests.size(); j++) {
                    if (sortedQuests.get(i).getMinLevel() < sortedQuests.get(j).getMinLevel()) {
                        Quest temp = sortedQuests.get(i);
                        sortedQuests.set(i, sortedQuests.get(j));
                        sortedQuests.set(j, temp);
                    }
                }
            }
        }

        return sortedQuests;
    }

    public ArrayList<User> sortWandererByName(boolean asc) {
        ArrayList<User> sortedWanderers = new ArrayList<>();
        sortedWanderers.addAll(getWanderers());

        if (asc) {
            for (int i = 0; i < sortedWanderers.size(); i++) {
                for (int j = i + 1; j < sortedWanderers.size(); j++) {
                    if (sortedWanderers.get(i).getName().compareTo(sortedWanderers.get(j).getName()) > 0) {
                        User temp = sortedWanderers.get(i);
                        sortedWanderers.set(i, sortedWanderers.get(j));
                        sortedWanderers.set(j, temp);
                    }
                }
            }
        } else {
            for (int i = 0; i < sortedWanderers.size(); i++) {
                for (int j = i + 1; j < sortedWanderers.size(); j++) {
                    if (sortedWanderers.get(i).getName().compareTo(sortedWanderers.get(j).getName()) < 0) {
                        User temp = sortedWanderers.get(i);
                        sortedWanderers.set(i, sortedWanderers.get(j));
                        sortedWanderers.set(j, temp);
                    }
                }
            }
        }
        return sortedWanderers;
    }

    public ArrayList<User> sortWandererByLevel(boolean asc) {
        ArrayList<User> sortedWanderers = new ArrayList<>();
        sortedWanderers.addAll(getWanderers());

        if (asc) {
            for (int i = 0; i < sortedWanderers.size(); i++) {
                for (int j = i + 1; j < sortedWanderers.size(); j++) {
                    if (((Wanderer) sortedWanderers.get(i)).getLevel() > ((Wanderer) sortedWanderers.get(j)).getLevel()) {
                        User temp = sortedWanderers.get(i);
                        sortedWanderers.set(i, sortedWanderers.get(j));
                        sortedWanderers.set(j, temp);
                    }
                }
            }
        } else {
            for (int i = 0; i < sortedWanderers.size(); i++) {
                for (int j = i + 1; j < sortedWanderers.size(); j++) {
                    if (((Wanderer) sortedWanderers.get(i)).getLevel() < ((Wanderer) sortedWanderers.get(j)).getLevel()) {
                        User temp = sortedWanderers.get(i);
                        sortedWanderers.set(i, sortedWanderers.get(j));
                        sortedWanderers.set(j, temp);
                    }
                }
            }
        }
        return sortedWanderers;
    }

    public void advanceDay() {
        this.currentDay += 1;
        for (User user : users) {
            if (user instanceof Wanderer) {
                Wanderer wanderer =((Wanderer)user);
                wanderer.setCurrentHp(wanderer.getMaxHp());
            }
        }

        for (Quest quest : quests) {
            quest.reset(); // this might not work idk
        }
    }

    public int getCurrentDay() { return this.currentDay; }

    public ArrayList<User> getWanderers() {
        ArrayList<User> wandererList = new ArrayList<>();
        for (User user : users) {
            if (user instanceof Wanderer) {
                wandererList.add(user);
            }
        }
        return wandererList;
    }

    public ArrayList<Monster> getMonsters() { return this.monsters; }
    public ArrayList<Quest> getQuests() { return this.quests; }

    public Monster findMonsterByName(String name) {
        for (Monster monster : monsters) {
            if (monster.getName().equals(name)){
                return monster;
            }
        }
        return null;
    }
}