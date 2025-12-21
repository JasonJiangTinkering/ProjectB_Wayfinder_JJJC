https://docs.google.com/document/d/1nNQsyo2jBvZUzeQs7jZi55blVh-QCDKSjt6TkenWHjE/edit?usp=sharing




Goal Set #1 Requirements
- `finderMap` class created with proper data structure
- Doubly-subscripted char array for maze layout
- Boolean array for tracking visited spots
- Data file in Goal 1 format (x for walls, p for paths, ! for start/end)

How to run:
Build or use prjBtestGoal1.jar
Run: java -jar prjBtestGoal1.jar dataFile.txt

What This Goal 1 Does:
- Reads a maze from a text file
- Creates a `finderMap` object to store the maze layout
- Displays the starting maze with walls (x), paths (p), and markers (!, #)
- Tests visiting valid path spots (shows as dots)
- Prevents visiting wall spots (x) - returns error
- Shows updated maze state after each visit
- Validates that only pathways can be visited
