

goalset4_makejar:
	jar cvfe testGoal4.jar TestGoal4 *.class *.java

goalset4_runjar:
	java -jar testGoal4.jar dataFile.txt

runjar4: goalset4_compilejava goalset4_makejar goalset4_runjar

goalset4_compilejava: TestGoal4.java
	find *.java > temp.txt
	javac @temp.txt
	javac TestGoal4.java

goalset4_runjava:
	java TestGoal4 dataFile.txt

run: goalset4_compilejava goalset4_runjava


goalset2_makejar:
	jar cvfe testGoal2.jar TestGoal2 *.class *.java

goalset2_runjar:
	java -jar testGoal2.jar dataFile.txt

runjar: goalset2_compilejava goalset2_makejar goalset2_runjar

goalset2_compilejava: TestGoal2.java
	find *.java > temp.txt
	javac @temp.txt
	javac TestGoal2.java

goalset2_runjava:
	java TestGoal2 dataFile.txt

goalset2run: goalset2_compilejava goalset2_runjava
	

