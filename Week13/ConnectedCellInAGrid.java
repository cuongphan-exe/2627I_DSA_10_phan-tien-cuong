import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */
    private static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
    private static int dfs(List<List<Integer>> a, int x, int y, List<List<Boolean>> visted) {
        visted.get(x).set(y, true);

        int count = 1;

        for (int i = 0; i < 8; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];
            if (newX >= 0 && newX < a.size() && newY >= 0 && newY < a.get(0).size()
                    && a.get(newX).get(newY) == 1
                    && visted.get(newX).get(newY) != true) {

                count += dfs(a, newX, newY, visted);
            }
        }

        return count;
    }
    public static int connectedCell(List<List<Integer>> matrix) {
        // Write your code here
        List <List<Boolean>> visted = new ArrayList<>();
        for (int i = 0; i < matrix.size(); i++) {
            List <Boolean> row = new ArrayList<>();

            for (int j = 0; j < matrix.get(0).size(); j++) {
                row.add(false);
            }
            visted.add(row);
        }

        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i < matrix.size(); i++) {
            for (int j = 0; j < matrix.get(0).size(); j++) {
                if (!visted.get(i).get(j) && matrix.get(i).get(j) == 1) {
                    maxArea = Math.max(maxArea, dfs(matrix, i, j, visted));
                }
            }
        }
        return maxArea;
    }

}

public class ConnectedCellInAGrid {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
