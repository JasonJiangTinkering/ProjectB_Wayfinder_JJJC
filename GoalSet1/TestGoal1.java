import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * TestGoal1 tests that the finderMap class works
 * reads a maze file and tests visiting valid spots and blocking walls
 * @author Joel Cipher
 * @version 1.0
 */
public class TestGoal1 {
    
    public static void main(String[] args) {
        
        // Make sure there is a filename
        if (args.length < 1) {
            System.out.println("Usage: java TestGoal1 <filename>");
            return;
        }
        
        // Read the file
        String mazeData = readFile(args[0]);
        if (mazeData == null) {
            System.out.println("Couldn't read the file!");
            return;
        }
        
        // Create the maze
        finderMap maze = new finderMap(mazeData);
        
        // Show the starting maze
        System.out.println("Starting maze:");
        System.out.println(maze.getString());
        
        // Try visiting some spots
        System.out.println("Trying to visit (1, 1)...");
        if (maze.setVisited(1, 1)) {
            System.out.println("Success!\n");
        } else {
            System.out.println("Can't visit that spot.\n");
        }
        
        System.out.println(maze.getString());
        
        // Try visiting another spot
        System.out.println("Trying to visit (2, 2)...");
        if (maze.setVisited(2, 2)) {
            System.out.println("Success!\n");
        } else {
            System.out.println("Can't visit that spot.\n");
        }
        
        System.out.println(maze.getString());
        
        // Try visiting a wall - this should fail
        System.out.println("Trying to visit a wall at (0, 0)...");
        if (maze.setVisited(0, 0)) {
            System.out.println("Success!\n");
        } else {
            System.out.println("Can't visit that spot (it's a wall).\n");
        }
        
        System.out.println(maze.getString());
    }
    
    // Helper to read a file into a string
    private static String readFile(String filename) {
        try {
            Scanner scanner = new Scanner(new File(filename));
            String content = "";
            
            while (scanner.hasNextLine()) {
                content += scanner.nextLine() + "\n";
            }
            
            scanner.close();
            return content;
            
        } catch (FileNotFoundException e) {
            return null;
        }
    }
}
