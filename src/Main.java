import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameLogic game = new GameLogic();
        
        System.out.println("🎮 CHAO MUNG DEN VOI GAME NHAP VAI 🎮");
        System.out.println("=====================================");
        
        boolean isPlaying = true;
        while (isPlaying) {
            game.showMenu();
            int choice = scanner.nextInt();
            isPlaying = game.handleMenuChoice(choice);
        }
        
        scanner.close();
        System.out.println("Cam on ban da choi game!");
    }
}