/**
 * finderMap holds the maze data and tracks visited spots
 * reads a maze from a string, lets you visit paths, and shows progress
 * 
 * @author Joel Cipher
 * @version 1.0
 */
public class finderMap {

    // Store the maze layout - 'x' for walls, 'p' for paths
    private char[][] map;

    // Keep track of where we've been
    private boolean[][] visited;

    // How big is the maze?
    private int rows;
    private int cols;

    int[] startinglocation = new int[2];
    int[] endinglocation = new int[2];
    boolean solved = false;

    // Takes the maze as a string and sets everything up
    public finderMap(String mapData) {
        // Split the string by line breaks to get each row
        String[] lines = mapData.split("\n");

        // Figure out dimensions
        rows = lines.length;
        cols = lines[0].length();

        // Make our arrays
        map = new char[rows][cols];
        visited = new boolean[rows][cols];

        // Fill in the map from the string
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols && j < lines[i].length(); j++) {
                map[i][j] = lines[i].charAt(j);
                if (map[i][j] == '!') {
                    endinglocation = new int[] { i, j };
                }
                if (map[i][j] == '#') {
                    startinglocation = new int[] { i, j };
                }
                visited[i][j] = false; // Nothing visited yet
            }
        }
    }

    // Check if a spot is a pathway (can we walk here?)
    public boolean getPath(int x, int y) {
        // Make sure we're not out of bounds
        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            System.out.println("Can't visit that spot, out of bounds.\n");

            return false;
        }

        // 'p' means path - can walk on it
        if (!(map[x][y] == 'p' || map[x][y] == '!' || map[x][y] == '#')) {
            System.out.println("Can't visit that spot (it's a wall).\n");
        }
        return (map[x][y] == 'p' || map[x][y] == '!' || map[x][y] == '#');
    }

    // Check if we've already visited a spot
    public boolean getVisited(int x, int y) {
        // Stay in bounds
        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            return false;
        }
        
        return visited[x][y];
    }

    // Mark a spot as visited but only if it's actually a path
    public boolean setVisited(int x, int y) {
        // Can't visit walls or out-of-bounds
        if (!getPath(x, y)) {
            return false;
        }

        visited[x][y] = true;
        return true;
    }

    public boolean setEmpty(int x, int y) {
        if (!getPath(x, y)) {
            return false;
        }

        visited[x][y] = false;
        return false;
    }

    // Show the current state of the maze
    public String getString() {
        String result = "";

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // If we've been here, show a dot. Otherwise show what's there
                if (visited[i][j]) {
                    result += ".";
                } else {
                    result += map[i][j];
                }
            }
            result += "\n"; // New line after each row
        }

        return result;
    }
}
