import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * TestGoal2 tests that the Flood fill class works
 * reads a maze file and solves it with flood fill
 * @author Jason Jiang
 * @version 1.0
 */
public class TestGoal2 {
    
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
        System.out.println("Solving maze:");
        floodFill.solveFromPostition(maze);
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

