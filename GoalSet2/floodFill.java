class floodFill {

    public static void solveFromPostition(finderMap maze){
        solveFromPostition(maze, maze.startinglocation[0], maze.startinglocation[1]);
    }

    public static void solveFromPostition(finderMap maze, int x, int y){
        System.out.println("moved to " + x+" " +y);
        if (x == maze.endinglocation[0]&& y == maze.endinglocation[1]){
            maze.solved = true;
        }
        if (maze.solved == false){
            if (!maze.getVisited(x,y) && maze.setVisited(x,y)) {
                solveFromPostition(maze, x+1, y);
                solveFromPostition(maze, x-1, y);
                solveFromPostition(maze, x, y-1);
                solveFromPostition(maze, x, y+1);
                if (maze.solved == false){
                    System.out.println("Walking back, this is a deadend");
                    maze.setEmpty(x, y);
                }
            } 
        }
        else{
            System.out.println("maze is already solved");
        }
    }



}
