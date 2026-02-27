import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

class Cell {
    int row, col;
    boolean wall;
    boolean visited;
    Cell parent;

    Cell(int r, int c) {
        row = r;
        col = c;
        wall = false;
        visited = false;
        parent = null;
    }
}

public class MazeSolverBFS extends JPanel {

    private static final int ROWS = 20;
    private static final int COLS = 20;
    private static final int SIZE = 30;

    private Cell[][] grid;
    private Cell start;
    private Cell end;

    private Queue<Cell> queue;
    private Timer timer;

    public MazeSolverBFS() {

        setPreferredSize(new Dimension(COLS * SIZE, ROWS * SIZE));
        setBackground(Color.WHITE);

        grid = new Cell[ROWS][COLS];
        queue = new LinkedList<>();

        initializeGrid();

        timer = new Timer(40, e -> bfsStep());

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                int row = e.getY() / SIZE;
                int col = e.getX() / SIZE;

                if (row < ROWS && col < COLS &&
                        grid[row][col] != start &&
                        grid[row][col] != end) {

                    grid[row][col].wall = !grid[row][col].wall;
                    repaint();
                }
            }
        });
    }

    private void initializeGrid() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                grid[i][j] = new Cell(i, j);

        start = grid[0][0];
        end = grid[ROWS - 1][COLS - 1];
    }

    private void startSearch() {
        resetVisited();
        queue.clear();

        start.visited = true;
        queue.add(start);

        timer.start();
    }

    private void bfsStep() {
        if (queue.isEmpty()) {
            timer.stop();
            return;
        }

        Cell current = queue.poll();

        if (current == end) {
            timer.stop();
            repaint();
            return;
        }

        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int[] d : directions) {
            int nr = current.row + d[0];
            int nc = current.col + d[1];

            if (nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS) {
                Cell neighbor = grid[nr][nc];

                if (!neighbor.visited && !neighbor.wall) {
                    neighbor.visited = true;
                    neighbor.parent = current;
                    queue.add(neighbor);
                }
            }
        }

        repaint();
    }

    private void resetVisited() {
        for (Cell[] row : grid)
            for (Cell c : row) {
                c.visited = false;
                c.parent = null;
            }
    }

    private void resetGrid() {
        timer.stop();
        for (Cell[] row : grid)
            for (Cell c : row) {
                c.wall = false;
                c.visited = false;
                c.parent = null;
            }
        repaint();
    }

    private void generateRandomMaze() {
        Random rand = new Random();
        for (Cell[] row : grid)
            for (Cell c : row)
                if (c != start && c != end)
                    c.wall = rand.nextInt(4) == 0;

        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {

                Cell c = grid[i][j];

                if (c.wall)
                    g.setColor(Color.BLACK);
                else if (c == start)
                    g.setColor(Color.GREEN);
                else if (c == end)
                    g.setColor(Color.RED);
                else if (c.visited)
                    g.setColor(new Color(173, 216, 230)); // Light blue
                else
                    g.setColor(Color.WHITE);

                g.fillRect(j * SIZE, i * SIZE, SIZE, SIZE);
                g.setColor(Color.GRAY);
                g.drawRect(j * SIZE, i * SIZE, SIZE, SIZE);
            }
        }

        // Draw final path
        Cell temp = end;
        g.setColor(Color.YELLOW);
        while (temp != null && temp.parent != null) {
            g.fillRect(temp.col * SIZE, temp.row * SIZE, SIZE, SIZE);
            temp = temp.parent;
        }
    }

    private static void createAndShowGUI() {

        JFrame frame = new JFrame("BFS Maze Solver");

        MazeSolverBFS panel = new MazeSolverBFS();

        JPanel buttonPanel = new JPanel();

        JButton startBtn = new JButton("Start");
        JButton resetBtn = new JButton("Reset");
        JButton randomBtn = new JButton("Random Maze");

        buttonPanel.add(startBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.add(randomBtn);

        startBtn.addActionListener(e -> panel.startSearch());
        resetBtn.addActionListener(e -> panel.resetGrid());
        randomBtn.addActionListener(e -> panel.generateRandomMaze());

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MazeSolverBFS::createAndShowGUI);
    }
}