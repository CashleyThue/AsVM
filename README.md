# AsVM

virtul machin that does assembly idk

## Installation
clone this repo, go to the folder with src and either do:
```
java src/VM.java
```
or
```
javac src/*.java ; java -cp src VM
```
the latter you can use to package into a jar.

### jar

compile into class files like the second method, then add manifest.txt:
```
Main-Class: VM
```
make sure there is a newline at the end of the file.

then do
```
jar -cfm <name>.jar manifest.txt -C src .
```
