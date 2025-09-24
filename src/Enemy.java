import java.util.Random;

public class Enemy {
    private String name;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private int expReward;
    private int goldReward;
    private String rarity;
    
    private static final String[] ENEMY_TYPES = {
        "Goblin", "Orc", "Skeleton", "Zombie", "Wolf", "Spider"
    };
    
    private static final String[] RARITIES = {
        "Thuong", "Hiem", "Elite", "Boss"
    };
    
    private static final Random random = new Random();
    
    public Enemy(int playerLevel) {
        double rarityRoll = random.nextDouble();
        if (rarityRoll < 0.6) this.rarity = RARITIES[0];
        else if (rarityRoll < 0.85) this.rarity = RARITIES[1];
        else if (rarityRoll < 0.95) this.rarity = RARITIES[2];
        else this.rarity = RARITIES[3];
        
        this.name = getRandomNameBasedOnRarity();
        
        int levelBonus = (int)((playerLevel - 1) * 0.5);
        int rarityMultiplier = getRarityMultiplier();
        
        this.maxHealth = (30 + (10 * levelBonus)) * rarityMultiplier;
        this.health = maxHealth;
        this.attack = (8 + (2 * levelBonus)) * rarityMultiplier;
        this.defense = (5 + levelBonus) * rarityMultiplier;
        this.expReward = (20 + (5 * levelBonus)) * rarityMultiplier;
        this.goldReward = (10 + (3 * levelBonus)) * rarityMultiplier;
    }
    
    private String getRandomNameBasedOnRarity() {
        String baseName = ENEMY_TYPES[random.nextInt(ENEMY_TYPES.length)];
        
        switch (rarity) {
            case "Hiem": return "Quai vat " + baseName + " manh me";
            case "Elite": return "Thu linh " + baseName;
            case "Boss": return "BOSS " + baseName + " toi thuong";
            default: return baseName;
        }
    }
    
    private int getRarityMultiplier() {
        switch (rarity) {
            case "Hiem": return 2;
            case "Elite": return 3;
            case "Boss": return 5;
            default: return 1;
        }
    }
    
    public int attack() {
        int baseDamage = (int)(attack * (0.7 + Math.random() * 0.6));
        
        if (random.nextDouble() < 0.1) {
            baseDamage *= 2;
            System.out.println("💥 DON DANH CHI MANG!");
        }
        
        return baseDamage;
    }
    
    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);
        health -= actualDamage;
        System.out.println("🎯 " + name + " nhan " + actualDamage + " sat thuong!");
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    public void displayInfo() {
        String rarityColor = "";
        switch (rarity) {
            case "Hiem": rarityColor = "🟦"; break;
            case "Elite": rarityColor = "🟪"; break;
            case "Boss": rarityColor = "🟥"; break;
            default: rarityColor = "⬜";
        }
        
        System.out.println(rarityColor + " " + name + " [" + rarity + "]");
        System.out.println(UI.createHealthBar(health, maxHealth, 15));
        System.out.println("⚔️ Sat thuong: " + attack + " 🛡️ Phong thu: " + defense);
    }
    
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getExpReward() { return expReward; }
    public int getGoldReward() { return goldReward; }
    public String getRarity() { return rarity; }
}