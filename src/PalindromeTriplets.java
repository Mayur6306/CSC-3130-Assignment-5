import java.util.*;

public class PalindromeTriplets {

    public static List<int[]> palindromeTriplets(String[] words) {

        List<int[]> result = new ArrayList<>();

        // If arr null or less than 3 elements, then no triplets
        if (words == null || words.length < 3) {
            return result;
        }

        int n = words.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {

                    // indices have to be different
                    if (i == j || j == k || i == k) {
                        continue;
                    }

                    // combines the words
                    String combined = words[i] + words[j] + words[k];

                    // Check if palindrome
                    if (isPalindrome(combined)) {
                        result.add(new int[]{i, j, k});
                    }
                }
            }
        }

        // returns all of the triplets
        return result;
    }

    private static boolean isPalindrome(String s) {

        s = s.toLowerCase();

        // two pointers
        int left = 0;
        int right = s.length() - 1;

        // checks each letter from left and right to check if they match
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }


    public static void main(String[] args) {
        String[] words = {"race", "car", "ecar", ""};

        List<int[]> result = palindromeTriplets(words);
        for (int[] arr: result){
            System.out.println(Arrays.toString(arr));
        }
    }
}
