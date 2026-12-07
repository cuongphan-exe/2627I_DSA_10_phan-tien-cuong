import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class RunningMedian {

    /*
     * Complete the 'runningMedian' function below.
     *
     * The function is expected to return a DOUBLE_ARRAY.
     * The function accepts INTEGER_ARRAY a as parameter.
     */

    public static List<Double> runningMedian(List<Integer> a) {
        // Write your code here
        PriorityQueue <Double> left = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue <Double> right = new PriorityQueue<>();
        List <Double> res = new ArrayList<>();
        for (int num: a) {
            if (left.isEmpty() || num <= left.peek()) left.add((double)num);
            else right.add((double)num);

            if (left.size() > right.size() + 1) {
                right.add(left.poll());
            }
            if (right.size() > left.size() + 1) {
                left.add(right.poll());
            }

            if (left.size() == right.size()) {
                res.add((left.peek() + right.peek())/2);
            }
            else if (left.size() > right.size()) res.add(left.peek());
            else res.add(right.peek());

        }
        return res;
    }

}

public class FindTheRunningMedian {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int aCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = IntStream.range(0, aCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<Double> result = RunningMedian.runningMedian(a);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
