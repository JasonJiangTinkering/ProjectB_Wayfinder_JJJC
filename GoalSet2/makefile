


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

run: goalset2_compilejava goalset2_runjava
	

