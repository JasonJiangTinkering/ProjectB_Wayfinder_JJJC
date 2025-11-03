goalset2_makejar:
	jar cvfe testGoal2.jar floodFill *.class *.java

goalset2_runjar:
	java -jar testGoal2.jar

runjar: goalset2_compilejava goalset2_makejar goalset2_runjar

goalset2_compilejava: 
	javac floodFill.java
	

goalset2_runjava:
	java floodFill

run: goalset2_compilejava goalset2_runjava
	

