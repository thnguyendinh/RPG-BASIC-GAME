import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SaveSystem {
    private static final String SAVE_FOLDER = "saves/";
    private static final String SAVE_EXTENSION = ".rpg";
    
    private static SaveSystem instance;
    
    private SaveSystem() {
        createSaveFolderIfNotExists();
    }
    
    public static SaveSystem getInstance() {
        if (instance == null) {
            instance = new SaveSystem();
        }
        return instance;
    }
    
    private void createSaveFolderIfNotExists() {
        File folder = new File(SAVE_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
            System.out.println("Da tao thu muc saves");
        }
    }
    
    public boolean saveGame(Player player, String saveName) {
        String filename = SAVE_FOLDER + saveName + SAVE_EXTENSION;
        
        try (FileOutputStream fileOut = new FileOutputStream(filename);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            
            GameSaveData saveData = new GameSaveData(player);
            out.writeObject(saveData);
            System.out.println("✅ Game da duoc luu: " + filename);
            return true;
            
        } catch (IOException e) {
            System.out.println("❌ Loi khi luu game: " + e.getMessage());
            return false;
        }
    }
    
    public GameSaveData loadGame(String saveName) {
        String filename = SAVE_FOLDER + saveName + SAVE_EXTENSION;
        
        try (FileInputStream fileIn = new FileInputStream(filename);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            
            GameSaveData saveData = (GameSaveData) in.readObject();
            System.out.println("✅ Game da duoc load: " + filename);
            return saveData;
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ Loi khi load game: " + e.getMessage());
            return null;
        }
    }
    
    public List<String> getSaveFiles() {
        List<String> saveFiles = new ArrayList<>();
        File folder = new File(SAVE_FOLDER);
        
        if (folder.exists()) {
            File[] files = folder.listFiles((dir, name) -> name.endsWith(SAVE_EXTENSION));
            
            if (files != null) {
                for (File file : files) {
                    String name = file.getName().replace(SAVE_EXTENSION, "");
                    saveFiles.add(name);
                }
            }
        }
        
        return saveFiles;
    }
    
    public boolean deleteSave(String saveName) {
        String filename = SAVE_FOLDER + saveName + SAVE_EXTENSION;
        File file = new File(filename);
        
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
}