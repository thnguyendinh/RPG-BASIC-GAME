import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String description;
    private int healAmount;
    private int price;
    
    public Item(String name, String description, int healAmount, int price) {
        this.name = name;
        this.description = description;
        this.healAmount = healAmount;
        this.price = price;
    }
    
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getHealAmount() { return healAmount; }
    public int getPrice() { return price; }
    
    @Override
    public String toString() {
        return name + " - " + description + " (Gia: " + price + " vang)";
    }
}