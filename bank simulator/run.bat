@echo off
REM === Set project base directory ===
cd /d "C:\Users\shiva\OneDrive\Desktop\Bank simulator\bank simulator\src"

REM === Compile all Java files with required libraries ===
javac -cp ".;..\lib\jcalendar-1.4.jar;..\lib\mysql-connector-java-8.0.28.jar" bank\management\*.java

REM === Run the main class (Change Login to Signupone if needed) ===
java -cp ".;..\lib\jcalendar-1.4.jar;..\lib\mysql-connector-java-8.0.28.jar" bank.management.Login
pause
