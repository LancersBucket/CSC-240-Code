package hw2;

import java.util.ArrayList;

// add your class here
public class MazeSolver {
    private char OPEN = '.';
    private char BLOCKED = '#';
    private char START = 'S';
    private char GOAL = 'G';
    private char MARKED = '+';
    private char UNMARKED = 'x';
    private char[][] maze;
    private ArrayList<String> mazePath = new ArrayList<String>();
    private int numCellsVisited;
    private int mazesSolved;
    private int mazesTried;

    public boolean solveMaze(char[][] maze) {
        mazesTried++;
        int col = 0;
        int row = 0;
        this.maze = maze;

        // Search for the starting cell
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                if (maze[i][j] == START) {
                    col = i;
                    row = j;
                    break;
                }
            }
        }

        // Set the start to open (for the algorithm), run it, and set it back to start
        this.maze[col][row] = OPEN;
        boolean result = findPath(col, row);
        this.maze[col][row] = START;

        if (result) {
            mazesSolved++;
        }
        else {
            mazePath.clear();
        }

        return result;
    }
    private boolean findPath(int col, int row) {
        // Bound checking
        if ((col < 0) || (col >= maze.length) || (row < 0) || (row >= maze[0].length)) {
            return false;
        }

        // If it's a goal then we found it
        if (maze[col][row] == GOAL) {
            return true;
        }
        // If it's not open, then it's not a valid path
        if ((maze[col][row] != OPEN) || (maze[col][row] == BLOCKED)) {
            return false;
        }

        // Mark the solution
        maze[col][row] = MARKED;

        // North
        if (findPath(col-1, row)) {
            mazePath.add(0,"North");
            return true;
        }
        // East
        if (findPath(col, row+1)) {
            mazePath.add(0,"East");
            return true;
        }
        // South
        if (findPath(col+1, row)) {
            mazePath.add(0,"South");
            return true;
        }
        // West
        if (findPath(col, row-1)) {
            mazePath.add(0,"West");
            return true;
        }

        // Unmark the cell and return false
        maze[col][row] = UNMARKED;
        return false;
    }
    public String[] getMoves() {
        String[] tmp = mazePath.toArray(new String[0]);
        mazePath.clear();
        return tmp;
    }
    public int getNumCellsVisited() {
        return numCellsVisited;
    }
    public double getPerformance() {
        return (double)mazesSolved/(double)mazesTried;
    }
}