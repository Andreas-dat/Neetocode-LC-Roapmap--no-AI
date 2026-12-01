package TwoPointer;

public class ContainerWithWater {
    public int maxArea(int[] height) {
        int start = 0;
        int end = height.length - 1;

        while(end -1 != start && (height[start] < height[start+1] || height[end] < height[end-1])) {
            if(height[start] > height[end]) {
                end--;
            }
            else{
                start++;
            }
        }
        int res = end - start;
        if(res == 1) {
            res = 2;

        }
        if(height[start] > height[end]) {
            return height[end] * res;
        }
        return height[start] * res;


    }
}
