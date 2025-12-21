import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * TestGoal3 checks that finderMap works with costs and step tracking
 * Tests hex cost parsing, visit numbering, backtracking, and solving
 * @author Joel Cipher
 * @version 1.0
 */
public class TestGoal3 {

    public static void main(String[] args) {
        // Make sure there is a filename
        if (args.length < 1) {
            System.out.println("Usage: java TestGoal3 <mazeFile>");
            return;
        }

        // Read the file
        String mazeData = readFile(args[0]);
        if (mazeData == null) {
            System.out.println("Couldn't read the file!");
            return;
        }

        // Set up the maze
        finderMap maze = new finderMap(mazeData);

        System.out.println("=== Initial Maze ===");
        System.out.println(maze.getString());

        // Make sure we have start and end markers
        int[] start = maze.getStart();
        int[] end = maze.getEnd();

        if (start == null || end == null) {
            System.out.println("Error: maze needs beginning (#) and end (!) markers");
            return;
        }

        System.out.println("Start: (" + start[0] + ", " + start[1] + ")");
        System.out.println("End: (" + end[0] + ", " + end[1] + ")\n");

        // Solve the maze
        System.out.println("=== Solving Maze ===");
        boolean solved = maze.solve();

        if (solved) {
            System.out.println("Solution found!\n");
            System.out.println("=== Solution Path ===");
            System.out.println(maze.getString());
            System.out.println("Total cost: " + maze.getTotalCost());
        } else {
            System.out.println("No solution exists.");
        }
    }

    // Pull the whole file into one string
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