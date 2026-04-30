import java.util.Arrays;
import java.util.HashSet;
public class DistinctAverages3 {
    public static void main(String[] args) {
        int[] nums = {1,100,2,3,4,99};
        System.out.printf("\nDistinct Averages: %d\n", distinctAverages(nums));
    }
    public static int distinctAverages(int[] nums) {
        if (nums.length < 2 || nums.length % 2 != 0) {
            return -1;
        }
        Arrays.sort(nums);
        HashSet<Double> uniqueAverages = new HashSet<>();
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            double average = ((double) nums[left] + (double) nums[right]) / 2;
            uniqueAverages.add(average);
            left += 1;
            right -= 1;
        }
        return uniqueAverages.size();
    }
}
