public class Sorting {

    public static int[] bubbleSort(int[] nums) {
        int n = nums.length, temp;
        boolean swapped;

        for(int i = 0; i < n; i++) {
            swapped = false;
            for(int j = 0; j < n - i - 1; j++) {
                if(nums[j] > nums[j + 1]) {
                    temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }

            if(!swapped) {
                break;
            }
        }
        return nums;
    }
}
