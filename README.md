# GezegenPostacilari (Planet Postmen)

A Java simulation of delivery robots moving across an alien planet, with a Swing GUI that replays the run step by step.

Several robots start on a grid map. Each robot has a different body type, and each terrain tile costs energy depending on that body. The robots follow a shared list of commands and try to reach the delivery ramp before their energy runs out.

## Features

- Object-oriented design: abstract `Zemin` (terrain), `Govde` (robot body) and `Komut` (command) classes, with one subclass per variant
- Five robot body types: `Paletli`, `Sicrayan`, `Havali`, `Kizakli`, `Cevik`
- Terrain types with their own movement and energy rules: dust storm, cratered rock, methane lake, ice crust, obstacle, lava and delivery ramp
- Map and command files with line-by-line validation (`DosyaHatasi` reports the file and line of an error)
- Swing GUI: map view, status panel, and start / back / play / forward / end buttons

## Input files

`harita.txt` (map):

```
BOYUT 12 8
ENERJI 24
ROBOT 1 HAVALI
HARITA
..IK...~KT~H
```

`BOYUT` is the width and height, `ENERJI` the starting energy, `ROBOT` assigns a body type to a robot number, and the grid follows `HARITA`. Lines starting with `#` are comments.

| Symbol | Terrain |
|--------|---------|
| `.` | Flat ground |
| `T` | Dust storm |
| `K` | Cratered rock |
| `~` | Methane lake |
| `I` | Ice crust |
| `X` | Obstacle |
| `H` | Delivery ramp |
| `L` | Lava |
| `1`-`9` | Robot start positions |

`komutlar.txt` (commands), one per line: `ILERI n` (move forward n steps), `SOL` (turn left), `SAG` (turn right). Text after `#` is a comment.

## Run

Requires JDK 8 or newer. From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

To use your own files: `java -cp out Main <map.txt> <commands.txt>`.

The console prints the final state of every robot, the number of deliveries and the remaining energy, then the GUI window opens.

## Project layout

```
src/
  Main.java          file parsing and simulation loop
  Arayuz.java        main window and playback controls
  HaritaPaneli.java  map drawing
  DurumPaneli.java   robot status panel
  Robot.java, Harita.java, Sabitler.java
  Zemin.java + terrain classes
  Govde.java + robot body classes
  Komut.java + Ileri / Sol / Sag
harita.txt, komutlar.txt   sample input
```
