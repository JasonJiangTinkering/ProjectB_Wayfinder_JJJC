/**
 * finderMap hosts the solution, through a maze 2d string array
 * Holds total costs.
 * 
 * Goal 4 version - 
 * @author Jason Jiang
 * @version 1.0\
 */

public class completeRoute {
    private char[][] map;
    private int[][] visited;

    private int rows;
    private int cols;
    int cost;

    
    public completeRoute(char[][] mapObject, int[][] visitedObject, int rows, int cols, int cost){

        this.rows = rows;
        this.cols = cols;
        this.map = new char[rows][cols];
        this.visited = new int [rows][cols];
        for (int i =0; i<mapObject.length;i++){
            for (int j =0 ; j< mapObject[i].length; j++){
                map[i][j] = mapObject[i][j];
            }
        }
        for (int i =0; i<visitedObject.length;i++){
            for (int j =0 ; j< visitedObject[i].length; j++){
                visited[i][j] = visitedObject[i][j];
            }
        }

        this.cost = cost;


    }

    public String getString(){
        String result = "";
        result += "Cost: "+ cost + "\n";

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Show step number if visited, otherwise the X to represent wall
                if (visited[i][j] > 0) {
                    result += String.format("%X", visited[i][j]);  // Hex for compact display
                } else {
                    result += "x";
                }
            }
            result += "\n";
        }
        
        return result;
    }
    // Idea, when we reach a solution, copy it over to here.
}
