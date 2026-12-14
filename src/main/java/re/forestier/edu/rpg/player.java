package re.forestier.edu.rpg;

import java.util.ArrayList;
import java.util.HashMap;

public class player {
    public String playerName;
    public String Avatar_name;
    private String AvatarClass;

    public Integer money;
    


    public int level;
    public int healthpoints;
    public int currenthealthpoints;
    protected int xp;


    public HashMap<String, Integer> abilities;
    public ArrayList<Item> inventory;
    public int maxWeight;
    public player(String playerName, String avatar_name, String avatarClass, int money, ArrayList<Item> inventory) {
        this(playerName, avatar_name, avatarClass, money, 20, inventory);
    }

    // Nouveau constructeur avec poids maximal personnalisable
    public player(String playerName, String avatar_name, String avatarClass, int money, int maxWeight, ArrayList<Item> inventory) {
        if (!avatarClass.equals("ARCHER") && !avatarClass.equals("ADVENTURER") && !avatarClass.equals("DWARF") && !avatarClass.equals("GOBLIN")) {
            return;
        }

        this.playerName = playerName;
        Avatar_name = avatar_name;
        AvatarClass = avatarClass;
        this.money = Integer.valueOf(money);
        this.maxWeight = maxWeight;
        this.inventory = inventory;
        this.abilities = UpdatePlayer.abilitiesPerTypeAndLevel().get(AvatarClass).get(1);
    }

    public String getAvatarClass () {
        return AvatarClass;
    }

    public void removeMoney(int amount) throws IllegalArgumentException {
        if (money - amount < 0) {
            throw new IllegalArgumentException("Player can't have a negative money!");
        }

        money = Integer.parseInt(money.toString()) - amount;
    }
    public void addMoney(int amount) {
        var value = Integer.valueOf(amount);
        money = money + (value != null ? value : 0);
    }
    public int retrieveLevel() {
        // (lvl-1) * 10 + round((lvl * xplvl-1)/4)
        HashMap<Integer, Integer> levels = new HashMap<>();
        levels.put(2,10); // 1*10 + ((2*0)/4)
        levels.put(3,27); // 2*10 + ((3*10)/4)
        levels.put(4,57); // 3*10 + ((4*27)/4)
        levels.put(5,111); // 4*10 + ((5*57)/4)
        levels.put(6, 216); // 5*10 + ((6*111)/4)
        levels.put(7, 438); // 6*10 + ((7*216)/4)
        
        if (xp < levels.get(2)) {
            return 1;
        }
        if (xp < levels.get(3)) {
            return 2;
        }
        if (xp < levels.get(4)) {
            return 3;
        }
        if (xp < levels.get(5)) {
            return 4;
        }
        if (xp < levels.get(6)) {
            return 5;
        }
        if (xp < levels.get(7)) {
            return 6;
        }
        return 7;
    }

    public int getXp() {
        return this.xp;
    }
    public int getCurrentWeight() {
        int total = 0;
        for (Item item : inventory) {
            total += item.getWeight();
        }
        return total;
    }

    public boolean addItem(Item item) {
        if (getCurrentWeight() + item.getWeight() > maxWeight) {
            return false;
        }
        inventory.add(item);
        return true;
    }

    public boolean sell(Item item) {
        if (inventory.remove(item)) {
            addMoney(item.getValue());
            return true;
        }
        return false;
    }
  
}