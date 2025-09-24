public class UI {
    public static String createBox(String text) {
        String border = "═".repeat(text.length() + 4);
        return "╔" + border + "╗\n" +
               "║  " + text + "  ║\n" +
               "╚" + border + "╝";
    }
    
    public static String createHealthBar(int current, int max, int length) {
        int filled = (int) ((double) current / max * length);
        int empty = length - filled;
        
        String bar = "█".repeat(filled) + "░".repeat(empty);
        return "[" + bar + "] " + current + "/" + max;
    }
    
    public static String createExpBar(int current, int max, int length) {
        int filled = (int) ((double) current / max * length);
        int empty = length - filled;
        
        String bar = "▓".repeat(filled) + "░".repeat(empty);
        return "[" + bar + "] " + current + "/" + max;
    }
    
    public static void displayMenu(String title, String[] options) {
        System.out.println("\n" + createBox(title));
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.print("Lua chon cua ban: ");
    }
    
    public static void showMessage(String type, String message) {
        String icon = "";
        switch (type) {
            case "success": icon = "✅"; break;
            case "error": icon = "❌"; break;
            case "warning": icon = "⚠️"; break;
            case "info": icon = "ℹ️"; break;
            default: icon = "💡";
        }
        System.out.println(icon + " " + message);
    }
}