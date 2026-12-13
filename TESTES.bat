@echo off
cd /d "%~dp0"

java -jar lib\junit-platform-console-standalone-6.2.0-M1.jar execute --disable-ansi-colors --class-path out\main --class-path out\test --scan-classpath out\test

pause