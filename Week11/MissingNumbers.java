import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class MissingNumberResult {

    /*
     * Complete the 'missingNumbers' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY arr
     *  2. INTEGER_ARRAY brr
     */

    public static List<Integer> missingNumbersHashMap(List<Integer> arr, List<Integer> brr) {
        //Su dung hash map
        List <Integer> missNums = new ArrayList<>();
        Map <Integer, Integer> mp = new HashMap();
        for (int num : brr) mp.put(num, mp.getOrDefault(num, 0) + 1);
        for (int num : arr) {
            mp.put(num, mp.get(num) - 1);
        }

        for (int x : mp.keySet()) {
            if (mp.get(x) > 0) missNums.add(x);
        }

        return missNums;
    }

    public static List<Integer> missingNumbersSort(List <Integer> arr, List<Integer> brr) {
        List <Integer> res = new ArrayList<>();
        Collections.sort(arr);
        Collections.sort(brr);

        int i = 0, j = 0;
        while (j < brr.size()) {
            if (i < arr.size() && arr.get(i).equals(brr.get(j))) {
                i++;
                j++;
            }
            else {
                if (res.isEmpty() || !res.get(res.size() - 1).equals(brr.get(j))) {
                    res.add(brr.get(j));
                }
                j++;
            }
        }

        return res;
    }

    public static List<Integer> missingNumbersCountingSort(List <Integer> arr, List <Integer> brr) {
        int maxVal = Integer.MIN_VALUE, minVal = Integer.MAX_VALUE;

        for (int x : brr) {
            if (x > maxVal) maxVal = x;
            if (x < minVal) minVal = x;
        }

        int range = maxVal - minVal + 1;

        int[] freq = new int[range];

        for (int x : brr) {
            freq[x - minVal]++;
        }
        for (int x : arr) {
            freq[x - minVal]--;
        }

        List <Integer> missing = new ArrayList<>();

        for (int i = 0; i < range; i++) {
            if (freq[i] > 0) missing.add(i + minVal);
        }

        return missing;
    }
}

public class MissingNumbers {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> result = MissingNumberResult.missingNumbersCountingSort(arr, brr);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
