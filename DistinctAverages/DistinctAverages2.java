import java.util.ArrayList;
import java.util.HashSet;
public class DistinctAverages2 {
    public static void main(String[] args) {
        int[] nums = {1,100,2,3,4,99};
        System.out.printf("\nDistinct Averages: %d\n", distinctAverages(nums));
    }
    public static int distinctAverages(int[] nums) {
        if (nums.length < 2 || nums.length % 2 != 0) {
            return -1;
        }
        HashSet<Double> uniqueAverages = new HashSet<>();
        ArrayList<Integer> validNums = new ArrayList<>();
        int maximum, minimum;
        int lastVisitedMaxIndex = 0, lastVisitedMinIndex = 0;
        double average;
        int[] newArr;
        while (!(nums.length == 0)) {
            lastVisitedMinIndex = 0;
            lastVisitedMaxIndex = 0;
            maximum = nums[0];
            minimum = nums[0];
            for (int index = 1; index < nums.length; index += 1) {
                if (nums[index] < minimum) {
                    minimum = nums[index];
                    lastVisitedMinIndex = index;
                }
                if (nums[index] > maximum) {
                    maximum = nums[index];
                    lastVisitedMaxIndex = index;
                }
            }
            average = ((double) nums[lastVisitedMinIndex] + (double) nums[lastVisitedMaxIndex]) / 2;
            uniqueAverages.add(average);
            newArr = new int[nums.length - 2];
            for (int index = 0; index < nums.length; index += 1) {
                if (index == lastVisitedMinIndex || index == lastVisitedMaxIndex) {
                    continue;
                }
                validNums.add(nums[index]);
            }
            for (int index = 0; index < newArr.length; index += 1) {
                newArr[index] = validNums.get(index);
            }
            nums = newArr;
            validNums.clear();
        }
        return uniqueAverages.size();
    }
}
