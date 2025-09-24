import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Shop {
    private List<Item> itemsForSale;
    private Scanner scanner;
    
    public Shop() {
        this.scanner = new Scanner(System.in);
        this.itemsForSale = new ArrayList<>();
        initializeShopItems();
    }
    
    private void initializeShopItems() {
        itemsForSale.add(new Item("Thuoc hoi mau nho", "Hoi 30 HP", 30, 15));
        itemsForSale.add(new Item("Thuoc hoi mau trung", "Hoi 60 HP", 60, 25));
        itemsForSale.add(new Item("Thuoc hoi mau lon", "Hoi 100 HP", 100, 40));
        itemsForSale.add(new Item("Thuoc giai doc", "Khoi trang thai nhiem doc", 0, 20));
        itemsForSale.add(new Item("Bua may man", "Tang kinh nghiem nhan duoc", 0, 50));
    }
    
    public void openShop(Player player) {
        System.out.println("\n" + UI.createBox("🏪 CUA HANG RPG 🏪"));
        System.out.println("Chao mung den voi cua hang! Vang cua ban: " + player.getGold() + " 🪙");
        
        boolean shopping = true;
        while (shopping) {
            displayShopItems();
            System.out.println("\n" + (itemsForSale.size() + 1) + ". Roi khoi cua hang");
            System.out.print("Chon vat pham muon mua: ");
            
            int choice = scanner.nextInt() - 1;
            
            if (choice == itemsForSale.size()) {
                shopping = false;
                System.out.println("Cam on ban! Hen gap lai!");
            } else if (choice >= 0 && choice < itemsForSale.size()) {
                buyItem(player, choice);
            } else {
                System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    private void displayShopItems() {
        System.out.println("\n--- VAT PHAM BAN ---");
        for (int i = 0; i < itemsForSale.size(); i++) {
            System.out.println((i + 1) + ". " + itemsForSale.get(i));
        }
    }
    
    private void buyItem(Player player, int itemIndex) {
        Item item = itemsForSale.get(itemIndex);
        
        if (player.spendGold(item.getPrice())) {
            if (player.addItem(item)) {
                System.out.println("✅ Da mua thanh cong: " + item.getName());
            } else {
                player.addGold(item.getPrice());
                System.out.println("❌ Tui do da day, khong the mua them!");
            }
        } else {
            System.out.println("❌ Khong du vang! Can: " + item.getPrice() + ", Hien co: " + player.getGold());
        }
    }
}