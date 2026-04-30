import java.util.HashSet;
public class DistinctAverages {
   public static void main(String[] args) {
       int[] nums = {1,100,2,3,4,99};
       System.out.printf("\nDistinct Averages: %d\n", distinctAverages(nums));
   }
   public static int distinctAverages(int[] nums) {
       if (nums.length < 2 || nums.length % 2 != 0) {
           return -1;
       }
       boolean done = false;
       int minimum = nums[0];
       int maximum = nums[0];
       int lastVisitedMaxIndex = 0;
       int lastVisitedMinIndex = 0;
       int currentEdge = 0;
       HashSet<Double> uniqueAverages = new HashSet<>();
       HashSet<Integer> lastVisitedIndexes = new HashSet<>();
       while (!done) {
           if (lastVisitedIndexes.size() == nums.length) {
               done = true;
           }
           if (currentEdge == 0) {
               while (currentEdge < nums.length) {
                   if (nums[currentEdge] >= maximum && !lastVisitedIndexes.contains(currentEdge)) {
                       maximum = nums[currentEdge];
                       lastVisitedMaxIndex = currentEdge;
                   }
                   if (nums[currentEdge] <= minimum && !lastVisitedIndexes.contains(currentEdge)) {
                       minimum = nums[currentEdge];
                       lastVisitedMinIndex = currentEdge;
                   }
                   currentEdge += 1;
               }
               lastVisitedIndexes.add(lastVisitedMaxIndex);
               lastVisitedIndexes.add(lastVisitedMinIndex);
               double average = ((double) minimum + (double) maximum) / 2;
               uniqueAverages.add(average);
               // switch places
               minimum = nums[lastVisitedMaxIndex];
               maximum = nums[lastVisitedMinIndex];
               currentEdge = nums.length - 1;
               continue;
           }
           if (currentEdge == nums.length - 1) {
               while (currentEdge >= 0) {
                   if (nums[currentEdge] >= maximum && !lastVisitedIndexes.contains(currentEdge)) {
                       maximum = nums[currentEdge];
                       lastVisitedMaxIndex = currentEdge;
                   }
                   if (nums[currentEdge] <= minimum && !lastVisitedIndexes.contains(currentEdge)) {
                       minimum = nums[currentEdge];
                       lastVisitedMinIndex = currentEdge;
                   }
                   currentEdge -= 1;
               }
               lastVisitedIndexes.add(lastVisitedMaxIndex);
               lastVisitedIndexes.add(lastVisitedMinIndex);
               double average = ((double) minimum + (double) maximum) / 2;
               uniqueAverages.add(average);
               // switch places
               minimum = nums[lastVisitedMaxIndex];
               maximum = nums[lastVisitedMinIndex];
               currentEdge = 0;
           }
       }
       return uniqueAverages.size();
   }
}
