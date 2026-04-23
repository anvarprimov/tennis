package w1d2;

import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        findMaxAndOccurrence(List.of(3, 5, 2, 5, 5, 5, 0));
    }
    public static void findMaxAndOccurrence(List<Integer> nums) {
        int max = Integer.MIN_VALUE;
        int maxCount = 0;
        for (Integer num : nums) {
            if(num == 0){
                break;
            }
            if(num == max){
                maxCount++;
            } else if(num > max){
                max = num;
                maxCount = 1;
            }
        }
        System.out.println("The largest number is " + max);
        System.out.println("The occurrence count of the largest number is " + maxCount);
    }
}
