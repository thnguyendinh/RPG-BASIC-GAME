import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private int experience;
    private int expToNextLevel;
    private int gold;
    private List<Item> inventory;
    private int maxInventorySize;
    
    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.health = 100;
        this.maxHealth = 100;
        this.attack = 15;
        this.defense = 10;
        this.experience = 0;
        this.expToNextLevel = 100;
        this.gold = 50;
        this.inventory = new ArrayList<>();
        this.maxInventorySize = 10;
        
        this.inventory.add(new Item("Thuoc hoi mau nho", "Hoi 30 HP", 30, 10));
        this.inventory.add(new Item("Thuoc hoi mau nho", "Hoi 30 HP", 30, 10));
    }
    
    public int attack() {
        return (int)(attack * (0.8 + Math.random() * 0.4));
    }
    
    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);
        health -= actualDamage;
        System.out.println(name + " nhan " + actualDamage + " sat thuong!");
    }
    
    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount);
        System.out.println(name + " hoi " + amount + " HP!");
    }
    
    public void gainExp(int exp) {
        experience += exp;
        System.out.println("Nhan " + exp + " kinh nghiem!");
        
        if (experience >= expToNextLevel) {
            levelUp();
        }
    }
    
    private void levelUp() {
        level++;
        experience -= expToNextLevel;
        expToNextLevel = (int)(expToNextLevel * 1.5);
        
        maxHealth += 20;
        health = maxHealth;
        attack += 5;
        defense += 3;
        
        System.out.println("✨ " + name + " da len cap " + level + "! ✨");
        System.out.println("Mau: " + health + "/" + maxHealth);
        System.out.println("Tan cong: " + attack);
        System.out.println("Phong thu: " + defense);
    }
    
    public boolean addItem(Item item) {
        if (inventory.size() < maxInventorySize) {
            inventory.add(item);
            return true;
        }
        System.out.println("Tui do da day!");
        return false;
    }
    
    public void useItem(int index) {
        if (index >= 0 && index < inventory.size()) {
            Item item = inventory.get(index);
            if (item.getHealAmount() > 0) {
                heal(item.getHealAmount());
                inventory.remove(index);
                System.out.println("Da su dung: " + item.getName());
            }
        }
    }
    
    public void displayInventory() {
        System.out.println("\n=== TUI DO ===");
        System.out.println("Vang: " + gold + " 🪙");
        if (inventory.isEmpty()) {
            System.out.println("Tui do trong rong!");
        } else {
            for (int i = 0; i < inventory.size(); i++) {
                System.out.println((i + 1) + ". " + inventory.get(i));
            }
        }
    }
    
    public void addGold(int amount) {
        gold += amount;
    }
    
    public boolean spendGold(int amount) {
        if (gold >= amount) {
            gold -= amount;
            return true;
        }
        return false;
    }
    
    public void displayStatus() {
        System.out.println("\n=== THONG TIN NHAN VAT ===");
        System.out.println("Ten: " + name);
        System.out.println("Cap: " + level);
        System.out.println("HP: " + health + "/" + maxHealth);
        System.out.println("EXP: " + experience + "/" + expToNextLevel);
        System.out.println("Tan cong: " + attack);
        System.out.println("Phong thu: " + defense);
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    // Getter methods
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getLevel() { return level; }
    public int getExperience() { return experience; }
    public int getExpToNextLevel() { return expToNextLevel; }
    public int getGold() { return gold; }
    public List<Item> getInventory() { return inventory; }
    public int getMaxInventorySize() { return maxInventorySize; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    
    // Setter methods for save system
    public void setLevel(int level) { this.level = level; }
    public void setHealth(int health) { this.health = health; }
    public void setMaxHealth(int maxHealth) { this.maxHealth = maxHealth; }
    public void setAttack(int attack) { this.attack = attack; }
    public void setDefense(int defense) { this.defense = defense; }
    public void setExperience(int experience) { this.experience = experience; }
    public void setExpToNextLevel(int expToNextLevel) { this.expToNextLevel = expToNextLevel; }
    public void setGold(int gold) { this.gold = gold; }
    
    private void clearInventory() {
        inventory.clear();
    }
    
    public void loadInventory(List<Item> items) {
        clearInventory();
        for (Item item : items) {
            addItem(item);
        }
    }
}