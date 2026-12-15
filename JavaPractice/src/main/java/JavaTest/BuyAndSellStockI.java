package JavaTest;
public class BuyAndSellStockI {
    public static int solution(int[] nums) {
        int n = nums.length;
        int maxi = nums[0];
        int mini = nums[0];
        int ans = 0;
        for(int i = 0; i < n; i++) {
            if(nums[i] > maxi) {
                maxi = Math.max(nums[i], maxi);
            }
            else if(nums[i] < mini) {
                mini = nums[i];
                maxi = nums[i];
            }
            ans = Math.max(maxi - mini, ans);
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{5,4,3,2,1};
        System.out.println(solution(nums));
    }
}
