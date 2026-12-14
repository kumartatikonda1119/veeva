package JavaTest;
public class BuyAndSellStockII {
    public static int solution(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for(int i = 0; i < n - 1; i++) {
            if(nums[i + 1] - nums[i] > 0) {
                ans += (nums[i + 1] - nums[i]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{5,4,3,2,1};
        System.out.println(solution(nums));
    }
}
