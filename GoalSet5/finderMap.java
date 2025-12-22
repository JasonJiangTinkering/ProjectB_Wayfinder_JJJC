/**
 * finderMap handles maze data with costs and step tracking for backtracking
 * Goal 4 version - finds the lowest-cost route among all possible paths
 * @author Joel Cipher & Jason Jiang
 * @version 4.0
 */
public class finderMap {
    // Maze layout
    private char[][] map;
    
    // Track when we visited each spot
    private int[][] visited;
    
    // Cost to walk on each pathway
    private int[][] costs;
    
    private int rows;
    private int cols;
    
    // Where does the maze start and end?
    private int startRow = -1, startCol = -1;
    private int endRow = -1, endCol = -1;
    
    // Track if we've solved it and the total cost
    private boolean solved = false;
    private int totalCost = 0;
    
    // Goal 4: track the best route found across all paths
    public int bestCost = Integer.MAX_VALUE;
    public completeRoute bestRoute = null;

    // Takes the maze as a string and parses costs and positions
    public finderMap(String mapData) {
        String[] lines = mapData.split("\n");
        rows = lines.length;
        cols = lines[0].length();
        
        map = new char[rows][cols];
        visited = new int[rows][cols];
        costs = new int[rows][cols];
        
        // Parse each character and figure out what it means
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols && j < lines[i].length(); j++) {
                char c = lines[i].charAt(j);
                map[i][j] = c;
                visited[i][j] = 0; // Nothing visited yet
                
                // Figure out costs and special markers
                if (c == '#') {
                    // # = beginning
                    startRow = i;
                    startCol = j;
                    costs[i][j] = 0;
                } else if (c == '!') {
                    // ! = end
                    endRow = i;
                    endCol = j;
                    costs[i][j] = 0;
                } else if (c == 'x' || c == 'X') {
                    // Both uppercase and lowercase represent walls
                    costs[i][j] = -1;
                } else {
                    // It's a hex digit - convert to cost
                    costs[i][j] = hexCharToInt(c);
                }
            }
        }
    }

    // Check if a spot is walkable (not a wall, inside bounds)
    public boolean getPath(int x, int y) {
        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            return false;
        }
        // Walkable if not an uppercase or lowercase wall
        char c = map[x][y];
        return c != 'x' && c != 'X';
    }

    // Get the cost of walking on this spot
    public int getCost(int x, int y) {
        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            return -1;
        }
        return costs[x][y];
    }

    // Get the step number we visited this spot (0 if never visited)
    public int getVisited(int x, int y) {
        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            return 0;
        }
        return visited[x][y];
    }

    // Mark a spot as visited with a specific step number
    public boolean setVisited(int x, int y, int stepNum) {
        // Can't visit walls or invalid spots
        if (!getPath(x, y)) {
            return false;
        }
        visited[x][y] = stepNum;
        return true;
    }

    // Clear a visited spot - used when backtracking out of dead ends
    public boolean unsetVisited(int x, int y) {
        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            return false;
        }
        if (visited[x][y] == 0) {
            return false; // Nothing to clear
        }
        visited[x][y] = 0;
        return true;
    }

    // Where does the maze start? Returns [row, col] or null
    public int[] getStart() {
        if (startRow != -1 && startCol != -1) {
            return new int[]{startRow, startCol};
        }
        return null;
    }

    // Where does the maze end? Returns [row, col] or null
    public int[] getEnd() {
        if (endRow != -1 && endCol != -1) {
            return new int[]{endRow, endCol};
        }
        return null;
    }

    // Convert hex character to actual number (0-15)
    private int hexCharToInt(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        } else if (c >= 'A' && c <= 'F') {
            return 10 + (c - 'A');
        } else if (c >= 'a' && c <= 'f') {
            return 10 + (c - 'a');
        }
        return 0; // Default if something weird happens
    }

    // Show the current state - visited spots show step numbers in hex
    public String getString() {
        String result = "";
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Show step number if visited, otherwise the original character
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

    // Wipe all visited markers - useful for testing
    public void resetVisited() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                visited[i][j] = 0;
            }
        }
        solved = false;
        totalCost = 0;
    }

    // Main entry point for solving - uses Goal 4 logic to find lowest-cost route
    public boolean solve() {
        if (startRow == -1 || endRow == -1) {
            return false; // Can't solve without start/end
        }
        
        solved = false;
        totalCost = 0;
        bestCost = Integer.MAX_VALUE;
        bestRoute = null;
        
        // Start the recursion from the beginning - explores ALL paths
        solveEverything(1, startRow, startCol, 0);
        
        // Copy the best route back to visited array for display
        if (solved && bestRoute != null) {
            totalCost = bestCost;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    visited[i][j] = bestRoute.visited[i][j];
                }
            }
        }
        
        return solved;
    }

    // Goal 4: Recursive solver that explores ALL paths and keeps the lowest cost
    // Uses backtracking to try every possible route through the maze
    private void solveEverything(int step, int row, int col, int costSoFar) {
        // Fell off the board
        if (row < 0 || row >= rows || col < 0 || col >= cols) return;
        
        // Hit a wall (uppercase or lowercase)
        if (map[row][col] == 'x' || map[row][col] == 'X') return;
        
        // Already visited this spot
        if (visited[row][col] != 0) return;
        
        // Mark this spot with the step number
        visited[row][col] = step;
        
        // Add cost of this spot
        int newCost = costSoFar + costs[row][col];
        
        // Check if we reached the end
        if (row == endRow && col == endCol) {
            // Found a complete route - check if it's the best so far
            if (newCost < bestCost) {
                bestCost = newCost;
                bestRoute = new completeRoute(map, visited, rows, cols, bestCost);
                solved = true;
            }
            // Continue exploring other paths through backtracking
        }
        
        // Try moving in all 4 directions (up, down, left, right)
        int[][] directions = {
            {1, 0},   // down
            {-1, 0},  // up
            {0, -1},  // left
            {0, 1}    // right
        };
        
        // Always explore all directions to find all possible routes
        for (int i = 0; i < directions.length; i++) {
            solveEverything(step + 1,
                         row + directions[i][0],
                         col + directions[i][1],
                         newCost);
        }
        
        // Backtrack - erase our mark to allow alternate paths
        visited[row][col] = 0;
    }

    // Get the total cost of the best solution
    public int getTotalCost() {
        return totalCost;
    }
}
