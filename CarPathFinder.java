import java.util.*;

// Car class
class Car {
    int row, col;
    String color;

    Car(int row, int col, String color) {
        this.row = row;
        this.col = col;
        this.color = color;
    }
}

public class Main {

    static int ROWS = 5;
    static int COLS = 5;

    static int[] dRow = {-1, 1, 0, 0};
    static int[] dCol = {0, 0, -1, 1};

    // Check valid move
    static boolean isValid(int r, int c, int[][] grid, boolean[][] visited) {
        return (r >= 0 && c >= 0 && r < ROWS && c < COLS
                && grid[r][c] == 0 && !visited[r][c]);
    }

    // BFS to find all paths
    static List<List<String>> findAllPaths(int[][] grid, int sr, int sc, int dr, int dc) {

        List<List<String>> allPaths = new ArrayList<>();
        Queue<List<int[]>> queue = new LinkedList<>();

        List<int[]> startPath = new ArrayList<>();
        startPath.add(new int[]{sr, sc});
        queue.add(startPath);

        while (!queue.isEmpty()) {

            List<int[]> path = queue.poll();
            int[] last = path.get(path.size() - 1);

            int r = last[0];
            int c = last[1];

            // Destination reached
            if (r == dr && c == dc) {
                List<String> formatted = new ArrayList<>();
                for (int[] p : path) {
                    formatted.add("(" + p[0] + "," + p[1] + ")");
                }
                allPaths.add(formatted);
                continue;
            }

            boolean[][] visited = new boolean[ROWS][COLS];
            for (int[] p : path) {
                visited[p[0]][p[1]] = true;
            }

            // Explore 4 directions
            for (int i = 0; i < 4; i++) {
                int newR = r + dRow[i];
                int newC = c + dCol[i];

                if (isValid(newR, newC, grid, visited)) {
                    List<int[]> newPath = new ArrayList<>(path);
                    newPath.add(new int[]{newR, newC});
                    queue.add(newPath);
                }
            }
        }

        return allPaths;
    }

    // Print original grid
    static void printGrid(int[][] grid) {
        System.out.println("\nGrid (0 = empty, 1 = blocked):");
        for (int[] row : grid) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    // 🔥 Print grid with selected path
    static void printPathOnGrid(int[][] grid, List<String> path) {

        String[][] display = new String[ROWS][COLS];

        // Copy grid
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (grid[i][j] == 1) {
                    display[i][j] = "X"; // blocked
                } else {
                    display[i][j] = "."; // empty
                }
            }
        }

        // Mark path with step numbers
        int step = 0;
        for (String p : path) {
            String temp = p.replace("(", "").replace(")", "");
            String[] parts = temp.split(",");

            int r = Integer.parseInt(parts[0]);
            int c = Integer.parseInt(parts[1]);

            display[r][c] = String.valueOf(step);
            step++;
        }

        // Print grid
        System.out.println("\nPath in Grid Form:");
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(display[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Grid: 1 = blocked (car present)
        int[][] grid = {
                {1, 0, 1, 0, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 1, 1, 0},
                {1, 0, 0, 0, 0},
                {0, 0, 1, 0, 1}
        };

        // Cars
        List<Car> cars = new ArrayList<>();
        cars.add(new Car(0, 0, "Red"));
        cars.add(new Car(0, 2, "Green"));
        cars.add(new Car(1, 1, "Blue"));
        cars.add(new Car(2, 2, "Red"));
        cars.add(new Car(4, 4, "Green"));

        printGrid(grid);

        // Select car
        System.out.println("\nEnter row and column of the car you want to move:");
        int sr = sc.nextInt();
        int scCol = sc.nextInt();

        Car selectedCar = null;
        for (Car car : cars) {
            if (car.row == sr && car.col == scCol) {
                selectedCar = car;
                break;
            }
        }

        if (selectedCar == null) {
            System.out.println("No car found at given position!");
            return;
        }

        System.out.println("Selected Car Color: " + selectedCar.color);

        // Make start empty
        grid[sr][scCol] = 0;

        // Destination
        System.out.println("\nEnter destination row and column:");
        int dr = sc.nextInt();
        int dc = sc.nextInt();

        // Find all paths
        List<List<String>> paths = findAllPaths(grid, sr, scCol, dr, dc);

        if (paths.isEmpty()) {
            System.out.println("No path found!");
            return;
        }

        // Show all paths
        System.out.println("\nAll Possible Paths:");
        for (int i = 0; i < paths.size(); i++) {
            System.out.println(i + ": " + paths.get(i));
        }

        // Choose path
        System.out.println("\nSelect path index:");
        int choice = sc.nextInt();

        if (choice >= 0 && choice < paths.size()) {
            System.out.println("\nCar moving...");

            List<String> selectedPath = paths.get(choice);

            for (String step : selectedPath) {
                System.out.println("Moving to " + step);
            }

            // 🔥 Show path visually
            printPathOnGrid(grid, selectedPath);

            System.out.println("Destination reached!");
        } else {
            System.out.println("Invalid choice!");
        }
    }
}
