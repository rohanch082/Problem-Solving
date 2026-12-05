class Solution {
    public int numOfSubarrays(int[] arr) {
        int MOD = 1_000_000_007;
        int odd = 0;
        int even = 1;
        int sum = 0;
        long ans = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if(sum % 2 == 0){
                ans += odd;
                even++;
            }
            else{
                ans += even;
                odd++;
            }
        }
    return (int) (ans % MOD);
    }
}