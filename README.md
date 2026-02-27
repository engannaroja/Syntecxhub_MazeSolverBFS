🧩 MazeSolverBFS

MazeSolverBFS is a Java implementation of the Breadth-First Search (BFS) algorithm to solve maze pathfinding problems. The program finds the shortest path from a starting point to a destination in a 2D grid-based maze.

📌 Overview

This project demonstrates how the BFS algorithm can be applied to solve unweighted shortest-path problems in grid environments such as mazes. Since BFS explores nodes level by level, it guarantees the shortest path when one exists.

🚀 Features

✅ Breadth-First Search (BFS) implementation

✅ Finds the shortest path in a maze

✅ Handles walls and blocked cells

✅ Uses queue-based traversal

✅ Tracks visited cells to avoid infinite loops

✅ Clean and beginner-friendly Java code

🧠 How the Algorithm Works

Start from the source cell.

Add it to a queue.

Visit all valid neighboring cells (up, down, left, right).

Mark visited cells to avoid revisiting.

Continue until the destination is found.

Reconstruct the shortest path.

Because BFS explores layer by layer, the first time the destination is reached, the shortest path is guaranteed.

🗂️ Project Structure
MazeSolverBFS.java   # Main file containing BFS implementation
🛠️ Technologies Used

Language: Java

Algorithm: Breadth-First Search (BFS)

Data Structure: Queue

▶️ How to Run
1️⃣ Compile the Program
javac MazeSolverBFS.java
2️⃣ Run the Program
java MazeSolverBFS
📊 Example Maze Representation

The maze is typically represented as a 2D array:

0 → Open path

1 → Wall / Blocked cell

S → Start

D → Destination

Example:

S 0 1 0
0 0 1 0
1 0 0 D
🎯 Learning Outcomes

This project helps you understand:

Graph traversal algorithms

Shortest path problems

Queue data structure usage

Grid-based pathfinding

Basic AI movement logic

📖 Use Cases

Academic learning

Algorithm practice

Coding interviews preparation

Game development basics

AI pathfinding demonstrations

Author
Roja
