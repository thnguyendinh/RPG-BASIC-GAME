import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GameSaveData implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String playerName;
    private int level;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private int experience;
    private int expToNextLevel;
    private int gold;
    private List<Item> inventory;
    
    public GameSaveData(Player player) {
        this.playerName = player.getName();
        this.level = player.getLevel();
        this.health = player.getHealth();
        this.maxHealth = player.getMaxHealth();
        this.attack = player.getAttack();
        this.defense = player.getDefense();
        this.experience = player.getExperience();
        this.expToNextLevel = player.getExpToNextLevel();
        this.gold = player.getGold();
        this.inventory = new ArrayList<>(player.getInventory());
    }
    
    public Player loadPlayer() {
        Player player = new Player(playerName);
        
        player.setLevel(level);
        player.setHealth(health);
        player.setMaxHealth(maxHealth);
        player.setAttack(attack);
        player.setDefense(defense);
        player.setExperience(experience);
        player.setExpToNextLevel(expToNextLevel);
        player.setGold(gold);
        player.loadInventory(inventory);
        
        return player;
    }
    
    public String getPlayerName() { return playerName; }
    public int getLevel() { return level; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getExperience() { return experience; }
    public int getExpToNextLevel() { return expToNextLevel; }
    public int getGold() { return gold; }
    public List<Item> getInventory() { return inventory; }
}