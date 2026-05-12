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

# Usage
run with the path to a file containing the program
## Instruction set:
| Instruction |  Operands   | Description |
| ----------- | ----------- | ----------- |
|PUSH|[value]|pushes a value to the stack, value can be a register or a number|
|POP|none|pops a value from the stack, removing it
|DUP|none|duplicates the top element of the stack
|COPY|[value] [value2]|copies [value] to [value2]. can copy from registers or stack and can copy to registers
|ADD, SUB, MUL, DIV|none|performs the corresponding operation on the top 2 elements of the stack
|CMP|none|compares the top 2 elements of the stack and if it is equal, set zeroFlag to true, otherwise False.
|JMP|address|unconditional jump to address
|JZ|address|jump to address if zeroFlag is True
|JNZ|address|jump to address if zeroFlag is False
|LABEL|address|sets an address to jump to
|PRINT|none|prints the top value of the stack to the console

You are given one stack denoted STK and 3 registers R0, R1 and R2
