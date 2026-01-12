import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        int[] nums = {2, 3, -8, 7, -1, 2, 3};

//        int[] nums = {0, 0, 0, 3, 12};
        int k = 4;
//        System.out.println(Assignment.maxSubarraySum(nums));

//        System.out.println(Arrays.toString(Assignment.moveZeros(nums)));

//        System.out.println(Arrays.toString(Assignment.rotateArray(nums, k)));

//        System.out.println(Assignment.generateParenthesis(3));



//        String[] receipt = {"Mango", "Tomatoes", "Milk", "Avocado", "Onions", "Beans"};
//        String target = "Avocado";
//
//        System.out.println(LinearSearch.findItem(receipt, target));

//        int[] values = new int[100];
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter a number between 1 and 100: ");
//        int target = scanner.nextInt();
//
//        System.out.println(BinarySearch.binarySearch(values, target));
//
//        scanner.close();

//        int[] temps = {73, 74, 75, 71, 69, 72, 76, 73};
//        System.out.println(Arrays.toString(Stacks.dailyTemperatures(temps)));

        int[][] grid = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };

        System.out.println(Queues.orangesRotting(grid));
    }
}
