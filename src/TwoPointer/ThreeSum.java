package TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        HashSet<List<Integer>> set2 = new HashSet<>();
        Arrays.sort(nums);
            for (int i = 0; i < nums.length -2; i++) {
                if(!set.add(nums[i])) {
                    continue;
                }

               int start = i +1;
               int end = nums.length - 1;
               while(end - start >= 1) {
                   int sum = nums[start] + nums[end] + nums[i];
                if (sum == 0) {
                    ArrayList<Integer> a = new ArrayList<>();
                    a.add(nums[start]);
                    a.add(nums[end]);
                    a.add(nums[i]);
                    if(set2.add(a)) {
                        res.add(a);
                    }
                    start++;
                }
                else if(sum > 0) {
                    end --;
                } else {
                    start++;
                }

            }


        }
        return res;
    }

}
