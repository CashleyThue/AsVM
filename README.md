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
### Stack manipulation
| Instruction | Operands                        | Description                                                                                                                                               |
| ----------- | ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `PUSH`      | `value`                         | Pushes a value onto the stack. Value can be an immediate (`IMM`), register (`R0–R2`), or stack peek (`STK`).                                              |
| `POP`       | none                            | Removes the top element of the stack.                                                                                                                     |
| `DUP`       | none                            | Duplicates the top element of the stack (`push peek(stack)`).                                                                                             |
| `COPY`      | `from` `to`                     | Copies a value from a source operand (immediate, register, or stack) to a destination (register supported; stack optionally depending on implementation). |

### Arithmetic
| Instruction | Operands | Description                                            |
| ----------- | -------- | ------------------------------------------------------ |
| `ADD`       | none     | Pops top two stack values and pushes their sum.        |
| `SUB`       | none     | Pops top two stack values and pushes their difference. |
| `MUL`       | none     | Pops top two stack values and pushes their product.    |
| `DIV`       | none     | Pops top two stack values and pushes their quotient.   |

### Comparisons/Flags
| Instruction | Operands | Description                                                               |
| ----------- | -------- | ------------------------------------------------------------------------- |
| `CMP`       | none     | Pops top two stack values, compares them, and sets `zeroFlag = (a == b)`. |

### Control Flow
| Instruction | Operands  | Description                                                                             |
| ----------- | --------- | --------------------------------------------------------------------------------------- |
| `JMP`       | `address` | Unconditional jump to bytecode address.                                                 |
| `JZ`        | `address` | Jumps if `zeroFlag == true`.                                                            |
| `JNZ`       | `address` | Jumps if `zeroFlag == false`.                                                           |
| `LABEL`     | `name`    | Compile-time marker only. Not emitted into bytecode. Used for resolving jump addresses. |

### IO
| Instruction | Operands | Description                                                                    |
| ----------- | -------- | ------------------------------------------------------------------------------ |
| `PRINT`     | none     | Pop and prints the top value of the stack. |

### Operand types
| Type  | Meaning                            |
| ----- | ---------------------------------- |
| `IMM` | Immediate literal value            |
| `REG` | Register access (`R0`, `R1`, `R2`) |
| `STK` | Stack peek (does not pop)          |

### Machine state
| Component | Description                           |
| --------- | ------------------------------------- |
| Stack     | Primary execution stack (`STK`)       |
| Registers | `R0`, `R1`, `R2` (integer storage)    |
| Flags     | `zeroFlag` used by `CMP`, `JZ`, `JNZ` |

You are given one stack denoted STK and 3 registers R0, R1 and R2

## Examples
### Basic Arithmetic (output: 21)
```
PUSH 10
PUSH 5
ADD
PRINT
```
### Ditto, but having some usage of registers (output: 15)
```
PUSH 7
COPY STK R0
POP

PUSH 3
COPY STK R1
POP

PUSH R0
PUSH R1
MUL
PRINT
```
### Conditional jump (output: 1)
```
PUSH 5
PUSH 5
CMP
JZ equal

PUSH 0
PRINT
JMP end

LABEL equal
PUSH 1
PRINT

LABEL end
```
### Loop (output: 0,1,2,3,4)
```
PUSH 0
COPY STK R0
POP

LABEL loop

PUSH R0
PUSH 5
CMP
JZ end

PUSH R0
PRINT

PUSH R0
PUSH 1
ADD
COPY STK R0
POP

JMP loop

LABEL end
```
### Everything (output: 13, 12, 11, 10, 9)
```
PUSH 3
COPY STK R0
POP

PUSH 10
COPY STK R1
POP

LABEL loop

PUSH R0
PUSH R1
ADD
PRINT

PUSH R0
PUSH 1
ADD
COPY STK R0
POP

PUSH R1
PUSH 2
SUB
COPY STK R1
POP

PUSH R1
PUSH 0
CMP
JNZ loop
```
