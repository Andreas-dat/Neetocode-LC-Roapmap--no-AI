package TwoPointer;

public class TwoSum {
    public int[] twoSum(int[] numbers, int target) {
        int start = 0;
        int end = numbers.length - 1;
        int sum;
        while(start < end) {
            sum = numbers[start] + numbers[end];
            if(sum == target) {
                int[] array = {start +1, end+1};
                return array;
            }
            if(target < sum) {
                end--;
            }
            else{
                start++;
            }
        }
        return null;

    }
}
