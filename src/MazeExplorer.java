import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 0 path, 1 wall, 2 exit
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 2, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        int pr = 1;
        int pc = 1;
        int moves = 0;

        System.out.println("Legend: # wall, . path, E exit, P player");
        System.out.println("Commands: up, down, left, right, exit");

        while (true) {
            // draw maze
            for (int i = 0; i < maze.length; i++) {
                for (int j = 0; j < maze[i].length; j++) {
                    if (i == pr && j == pc) {
                        System.out.print("P ");
                    } else if (maze[i][j] == 1) {
                        System.out.print("# ");
                    } else if (maze[i][j] == 2) {
                        System.out.print("E ");
                    } else {
                        System.out.print(". ");
                    }
                }
                System.out.println();
            }

            System.out.print("Move: ");
            String cmd = sc.nextLine();

            int nr = pr;
            int nc = pc;

            if (cmd.equals("up")) {
                nr--;
            } else if (cmd.equals("down")) {
                nr++;
            } else if (cmd.equals("left")) {
                nc--;
            } else if (cmd.equals("right")) {
                nc++;
            } else if (cmd.equals("exit")) {
                System.out.println("You quit. Moves: " + moves);
                break;
            } else {
                System.out.println("Invalid command");
                continue;
            }

            if (nr < 0 || nr >= maze.length || nc < 0 || nc >= maze[0].length) {
                System.out.println("Out of the maze");
                continue;
            }
            if (maze[nr][nc] == 1) {
                System.out.println("Wall!");
                continue;
            }

            pr = nr;
            pc = nc;
            moves++;
            System.out.println("Player moves one cell " + cmd);

            if (maze[pr][pc] == 2) {
                System.out.println("You found the exit!");
                System.out.println("Moves: " + moves);
                break;
            }
        }
    }
}
