import java.util.ArrayList;
import java.util.List;

public class Assignment {

    //Question 1: Maximum Subarray Sum: Kadane's Algorithm
    public static int maxSubarraySum(int[] nums) { //{2, 3, -8, 7, -1, 2, 3} Output = 11
        int n = nums.length;
        int results = nums[0];
        int largestSum = nums[0];

       for(int i = 1; i < n; i++) {
           results = Math.max(results + nums[i], nums[i]);

           if(results > largestSum) {
               largestSum = results;
           }
       }
       
       return largestSum;
    }


    //Question 2: Rotate Array: Efficient k-Step Right Rotation
    public static int[] rotateArray(int[] nums, int k) { //{3, 1, 2} k = 4
        int n = nums.length;
        k = k % n; // for cases where k > n

        // Step 1: swapping the entire array
        swap(nums, 0, n - 1);

        // Step 2: swapping the first k elements
        swap(nums, 0, k - 1);

        // Step 3: swapping the remaining elements
        swap(nums, k, n - 1);

        return nums;
    }

    private static void swap(int[] nums, int start, int end) {
        for (int i = start, j = end; i < j; i++, j--) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }


    //Question 3: Move Zeroes: In-Place and Relative Order Preservation
    public static int[] moveZeros(int[] nums) {
       int  n = nums.length;
       int tempOne = 0, tempTwo = 0;


        for(int i = 0; i < n-1; i++) {
            for(int j = i+1; j < n; j++) {
                if(nums[i] == 0 && nums[j] != 0) {
                    tempOne = nums[i];
                    tempTwo = nums[j];

                    nums[i] = tempTwo;
                    nums[j] = tempOne;
                }
            }
        }

        return nums;

    }

    private static void backtracking (int n, int open, int close, StringBuilder current, List<String> combination) {
        if(current.length() == n * 2) {
            combination.add(current.toString());
            return;
        }

        if (open < n) {
            current.append("(");
            backtracking(n, open + 1, close, current, combination);
            current.deleteCharAt(current.length() - 1);
        }

        if(close < open) {
            current.append(")");
            backtracking(n, open, close + 1, current, combination);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static  List<String> generateParenthesis(int n) {

       if(n<0) {
           return null;
       }

       List<String> combinations = new ArrayList<>();

        backtracking(n, 0, 0, new StringBuilder(), combinations);

       return combinations;


    }

}
