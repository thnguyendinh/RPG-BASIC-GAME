import java.util.Scanner;
import java.util.List;
import java.util.Random;

public class GameLogic {
    private Player player;
    private Scanner scanner;
    private Random random;
    private boolean gameRunning;
    private Shop shop;
    private int battleCount;
    private SaveSystem saveSystem;
    
    public GameLogic() {
        scanner = new Scanner(System.in);
        random = new Random();
        gameRunning = true;
        shop = new Shop();
        battleCount = 0;
        saveSystem = SaveSystem.getInstance();
        initializeGame();
    }
    
    private void initializeGame() {
        UI.showMessage("info", "Chao mung den voi RPG Game!");
        
        System.out.println("\n" + UI.createBox("🎮 LUA CHON 🎮"));
        System.out.println("1. Game moi");
        System.out.println("2. Load game");
        System.out.print("Lua chon: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 2) {
            if (!loadGameMenu()) {
                createNewGame();
            }
        } else {
            createNewGame();
        }
    }
    
    private void createNewGame() {
        System.out.print("Nhap ten nhan vat: ");
        String playerName = scanner.nextLine();
        player = new Player(playerName);
        UI.showMessage("success", "Xin chao " + playerName + "! Hay bat dau cuoc phieu luu!");
    }
    
    public void showMenu() {
        String[] menuOptions = {
            "Di phieu luu 🗺️",
            "Xem thong tin nhan vat 👤", 
            "Xem tui do 🎒",
            "Vao cua hang 🏪",
            "Luu game 💾",
            "Load game 📂",
            "Nghi ngoi (hoi mau) 💤",
            "Thoat game 🚪"
        };
        UI.displayMenu("MENU CHINH", menuOptions);
    }
    
    public boolean handleMenuChoice(int choice) {
        switch (choice) {
            case 1: startAdventure(); break;
            case 2: player.displayStatus(); break;
            case 3: player.displayInventory(); break;
            case 4: shop.openShop(player); break;
            case 5: saveGameMenu(); break;
            case 6: loadGameMenu(); break;
            case 7: rest(); break;
            case 8: return false;
            default: UI.showMessage("error", "Lua chon khong hop le!");
        }
        return true;
    }
    
    private void startAdventure() {
        battleCount++;
        UI.showMessage("info", "Ban buoc vao khu rung bi an... (Tran thu " + battleCount + ")");
        
        double event = random.nextDouble();
        
        if (event < 0.6) {
            battle();
        } else if (event < 0.8) {
            findItem();
        } else if (event < 0.9) {
            findTreasure();
        } else {
            nothingHappens();
        }
    }
    
    private void battle() {
        Enemy enemy = new Enemy(player.getLevel());
        
        System.out.println("\n" + UI.createBox("⚔️ GAP QUAI VAT ⚔️"));
        enemy.displayInfo();
        System.out.println("\n" + UI.createHealthBar(player.getHealth(), player.getMaxHealth(), 20) + " " + player.getName());
        
        while (player.isAlive() && enemy.isAlive()) {
            displayBattleMenu();
            int choice = scanner.nextInt();
            
            handleBattleChoice(choice, enemy);
            
            if (!enemy.isAlive()) {
                winBattle(enemy);
                break;
            }
            if (!player.isAlive()) {
                gameOver();
                break;
            }
        }
    }
    
    private void displayBattleMenu() {
        String[] battleOptions = {
            "Tan cong ⚔️",
            "Dung vat pham 🧪", 
            "Chay tron 🏃‍♂️"
        };
        UI.displayMenu("LUA CHON CHIEN DAU", battleOptions);
    }
    
    private void handleBattleChoice(int choice, Enemy enemy) {
        switch (choice) {
            case 1:
                performAttack(enemy);
                break;
                
            case 2:
                useItemInBattle();
                if (enemy.isAlive()) {
                    enemyAttack(enemy);
                }
                break;
                
            case 3:
                if (attemptEscape()) {
                    UI.showMessage("success", "Ban da chay tron thanh cong!");
                    return;
                } else {
                    UI.showMessage("error", "Chay tron that bai!");
                    enemyAttack(enemy);
                }
                break;
                
            default:
                UI.showMessage("error", "Lua chon khong hop le!");
        }
    }
    
    private void performAttack(Enemy enemy) {
        int playerDamage = player.attack();
        UI.showMessage("info", player.getName() + " tan cong gay " + playerDamage + " sat thuong!");
        enemy.takeDamage(playerDamage);
        
        if (enemy.isAlive()) {
            enemyAttack(enemy);
        }
    }
    
    private void enemyAttack(Enemy enemy) {
        int enemyDamage = enemy.attack();
        UI.showMessage("warning", enemy.getName() + " tan cong gay " + enemyDamage + " sat thuong!");
        player.takeDamage(enemyDamage);
    }
    
    private void useItemInBattle() {
        if (player.getInventory().isEmpty()) {
            UI.showMessage("error", "Tui do trong rong!");
            return;
        }
        
        player.displayInventory();
        System.out.print("Chon vat pham muon su dung: ");
        int itemChoice = scanner.nextInt() - 1;
        
        if (itemChoice >= 0 && itemChoice < player.getInventory().size()) {
            player.useItem(itemChoice);
        } else {
            UI.showMessage("error", "Lua chon khong hop le!");
        }
    }
    
    private boolean attemptEscape() {
        return random.nextDouble() < 0.6;
    }
    
    private void winBattle(Enemy enemy) {
        UI.showMessage("success", "🎉 Chien thang! " + enemy.getName() + " da bi danh bai!");
        player.gainExp(enemy.getExpReward());
        player.addGold(enemy.getGoldReward());
        UI.showMessage("info", "Nhan duoc " + enemy.getExpReward() + " EXP va " + enemy.getGoldReward() + " vang!");
        
        if (random.nextDouble() < 0.1) {
            Item randomItem = generateRandomItem();
            if (player.addItem(randomItem)) {
                UI.showMessage("success", "Nhan duoc vat pham: " + randomItem.getName());
            }
        }
    }
    
    private void findItem() {
        Item foundItem = generateRandomItem();
        UI.showMessage("success", "🎁 Ban tim thay: " + foundItem.getName());
        
        if (player.addItem(foundItem)) {
            UI.showMessage("info", "Da them vao tui do!");
        }
    }
    
    private void findTreasure() {
        UI.showMessage("success", "💎 Ban tim thay mot ruong bau!");
        int goldFound = 20 + random.nextInt(30);
        player.addGold(goldFound);
        UI.showMessage("info", "Tim thay " + goldFound + " vang!");
        
        Item treasureItem = new Item("Bao vat", "Vat pham quy hiem", 50, 100);
        if (player.addItem(treasureItem)) {
            UI.showMessage("success", "Tim thay bao vat: " + treasureItem.getName());
        }
    }
    
    private void nothingHappens() {
        UI.showMessage("info", "🌲 Ban di lang thang mot luc nhung khong tim thay gi...");
    }
    
    private Item generateRandomItem() {
        Item[] commonItems = {
            new Item("Thuoc hoi mau nho", "Hoi 30 HP", 30, 15),
            new Item("Thuoc hoi mau trung", "Hoi 60 HP", 60, 25),
            new Item("Thuoc giai doc", "Khoi trang thai nhiem doc", 0, 20)
        };
        return commonItems[random.nextInt(commonItems.length)];
    }
    
    private void saveGameMenu() {
        System.out.println("\n" + UI.createBox("💾 LUU GAME 💾"));
        System.out.print("Nhap ten file save: ");
        String saveName = scanner.nextLine();
        
        if (saveSystem.saveGame(player, saveName)) {
            UI.showMessage("success", "Game da duoc luu thanh cong!");
        } else {
            UI.showMessage("error", "Luu game that bai!");
        }
    }
    
    private boolean loadGameMenu() {
        System.out.println("\n" + UI.createBox("📂 LOAD GAME 📂"));
        
        List<String> saveFiles = saveSystem.getSaveFiles();
        
        if (saveFiles.isEmpty()) {
            UI.showMessage("warning", "Khong co file save nao!");
            return false;
        }
        
        System.out.println("Danh sach file save:");
        for (int i = 0; i < saveFiles.size(); i++) {
            System.out.println((i + 1) + ". " + saveFiles.get(i));
        }
        System.out.println((saveFiles.size() + 1) + ". Huy");
        
        System.out.print("Chon file save: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice > 0 && choice <= saveFiles.size()) {
            String saveName = saveFiles.get(choice - 1);
            GameSaveData saveData = saveSystem.loadGame(saveName);
            
            if (saveData != null) {
                player = saveData.loadPlayer();
                UI.showMessage("success", "Da load game: " + saveName);
                player.displayStatus();
                return true;
            }
        }
        
        return false;
    }
    
    private void rest() {
        int healAmount = player.getMaxHealth() / 2;
        player.heal(healAmount);
        UI.showMessage("success", "💤 Ban nghi ngoi va hoi " + healAmount + " HP!");
    }
    
    private void gameOver() {
        System.out.println("\n" + UI.createBox("💀 GAME OVER 💀"));
        System.out.println("Cap do dat duoc: " + player.getLevel());
        System.out.println("So tran da chien dau: " + battleCount);
        System.out.println("Vang tich luy: " + player.getGold());
        gameRunning = false;
    }
    
    public boolean isGameRunning() {
        return gameRunning;
    }
}