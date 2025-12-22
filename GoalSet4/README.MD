Goal Set #3 Requirements
- finderMap uses int[][] visited and int[][] costs
- Goal 3 file format: x/X walls, # start, ! end, hex costs 0–F
- Recursive solver with backtracking and total cost tracking

How to run:
Build or use prjBtestGoal3.jar
Run: java -jar prjBtestGoal3.jar dataFile.txt

What This Goal 3 Does:
- Reads a weighted maze and solves it with flood-fill–style recursion
- Prints the solution path as numbered steps plus the total cost
