package graphs.ratmaze;

public class Main {

    public static void main(String[] args) {

        RatMaze ratMaze = new RatMaze();
        int[][] maze = {{1, 1, 1, 0, 1}, {1, 0, 1, 1, 1}, {0, 0, 1, 1, 1}, {1, 0, 0, 1, 1}, {1, 0, 0, 0, 1}};

        System.out.println(ratMaze.ratInMaze(maze));

    }
}
