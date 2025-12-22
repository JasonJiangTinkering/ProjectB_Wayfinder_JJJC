/**
 * completeRoute stores a complete solution path through the maze
 * Holds a snapshot of the map, visited steps, and total cost
 * 
 * Goal 4 version
 * @author Jason Jiang
 * @version 1.0
 */
public class completeRoute {
    private char[][] map;
    int[][] visited;  // Package-private for finderMap access
    private int rows;
    private int cols;
    int cost;

    // Takes a snapshot of the current maze state
    public completeRoute(char[][] mapObject, int[][] visitedObject, int rows, int cols, int cost) {
        this.rows = rows;
        this.cols = cols;
        this.cost = cost;
        
        // Deep copy the map
        this.map = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.map[i][j] = mapObject[i][j];
            }
        }
        
        // Deep copy the visited array
        this.visited = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.visited[i][j] = visitedObject[i][j];
            }
        }
    }

    // Show the solution path with step numbers in hex
    public String getString() {
        String result = "";
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Show step number if visited, otherwise show the original character
                if (visited[i][j] > 0) {
                    result += String.format("%X", visited[i][j]); // Hex for compact display
                } else {
                    result += map[i][j];
                }
            }
            result += "\n";
        }
        return result;
    }

    // Get the total cost of this route
    public int getCost() {
        return cost;
    }
}
