package TwoPointer;

public class ContainerWithWater {
    public int maxArea(int[] height) {
        int start = 0;
        int end = height.length - 1;
        int max;
        int resMax = 0;

        while(start != end ) {
            if(height[start] > height[end]) {
                max = height[end] * (end - start);
                if(max > resMax) {
                    resMax = max;
                }
                end--;
            }
            else{
                max = height[start] * (end - start);
                if(max > resMax) {
                    resMax = max;
                }
                start++;
            }
        }
        return resMax;


    }
}
