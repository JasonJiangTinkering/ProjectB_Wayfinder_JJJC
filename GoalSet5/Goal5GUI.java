import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * Simple GUI that reads a maze, solves it, and shows the result
 * Grid of labels displays the maze with the solution path marked
 * @author Joel Cipher
 * @version 1.0
 */
public class Goal5GUI extends Application {

    // Maze file we'll read from
    private static final String MAZE_FILE = "dataFile.txt";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        // Read the maze and solve it using finderMap
        String mazeData = readFile(MAZE_FILE);
        finderMap maze = new finderMap(mazeData);
        boolean solved = maze.solve();

        // Layout: maze grid in center, status message at bottom
        BorderPane root = new BorderPane();
        root.setCenter(buildMazeGrid(maze));

        String statusText;
        if (solved) {
            statusText = "Solution found. Total cost: " + maze.getTotalCost();
        } else {
            statusText = "No solution exists for this maze.";
        }
        root.setBottom(new Label(statusText));

        stage.setTitle("Goal Set 5 - Maze Solver");
        stage.setScene(new Scene(root));
        stage.show();
    }

    // Create the grid that displays the maze
    private GridPane buildMazeGrid(finderMap maze) {
        GridPane grid = new GridPane();
        
        // Get the maze as a multi-line string and split it into rows
        String[] lines = maze.getString().split("\n");

        // Build a label for each character in the maze
        for (int row = 0; row < lines.length; row++) {
            String line = lines[row];
            for (int col = 0; col < line.length(); col++) {
                char c = line.charAt(col);
                Label cell = new Label(String.valueOf(c));
                cell.setMinSize(20, 20);

                // Color walls, start, and end differently
                if (c == 'x' || c == 'X') {
                    cell.setStyle("-fx-background-color: lightgray;");
                } else if (c == '#') {
                    cell.setStyle("-fx-background-color: lightgreen;");
                } else if (c == '!') {
                    cell.setStyle("-fx-background-color: lightcoral;");
                }

                grid.add(cell, col, row);
            }
        }
        return grid;
    }

    // Read entire file into a single string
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
            // Won't happen since the file exists
            return "";
        }
    }
}

