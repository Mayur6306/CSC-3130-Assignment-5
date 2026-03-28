import java.util.*;

public class RadixSort {

    public static void radixSort(String[] arr) {
        // null arr or 0/1 elements already sorted
        if (arr == null || arr.length <= 1) {
            return;
        }

        // finds longest string
        int maxLen = 0;
        for (String s : arr) {
            if (s.length() > maxLen) {
                maxLen = s.length();
            }
        }

        // 27 buckets for all letters and special chars
        List<List<String>> buckets = new ArrayList<>();
        for (int i = 0; i < 27; i++) {
            buckets.add(new ArrayList<>());
        }

        // goes right to left thru each string
        for (int pos = maxLen - 1; pos >= 0; pos--) {

            // adds each string to its
            for (String s : arr) {
                int bucketIndex = getBucketIndex(s, pos);
                buckets.get(bucketIndex).add(s);
            }

            // adds each string back from the buckets to the arr
            int index = 0;
            for (List<String> bucket : buckets) {
                for (String s : bucket) {
                    arr[index++] = s;
                }
            }

            // clear buckets
            for (List<String> bucket: buckets) {
                bucket.clear();
            }
        }
    }

    private static int getBucketIndex(String s, int pos) {
        // If string is too short, goes to bucket 0
        if (pos >= s.length()) {
            return 0;
        }

        char c = Character.toLowerCase(s.charAt(pos));

        // a-z go to buckets 1-27
        if (c >= 'a' && c <= 'z') {
            return (c - 'a') + 1;
        }

        // special characters go to bucket 0
        return 0;
    }

    public static void main(String[] args) {

        String[] arr = {
                "google", "gojo", "amazingly", "jogo", "luna",
                "pup", "solas", "solo", "pupperino", "amaterasu",
                "amazon", "puppy", "hydra", "amazonia", "vueltiao"
        };

        radixSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
