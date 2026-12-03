class Solution {
     static final long M1 = 1_000_000_007L, M2 = 998_244_353L;
    static final long B1 = 911_382_323L, B2 = 972_663_749L;
    static final long OFF = 2_000_000_000L;

    boolean solve(int[] nums, int length) {
        HashMap<Long, Integer> map = new HashMap<>();
        int i = 0;
        int n = nums.length;
        int j = 0;

        // B^(length-1), pehla element nikalne ke kaam aayega
        long p1 = 1, p2 = 1;
        for (int k = 0; k < length - 1; k++) {
            p1 = p1 * B1 % M1;
            p2 = p2 * B2 % M2;
        }

        long h1 = 0, h2 = 0;   // ye tumhare "str" ki jagah hain

        while (j < n) {
            // str += nums[j] + "#"  ki jagah:
            long in = nums[j] + OFF;
            h1 = (h1 * B1 + in) % M1;
            h2 = (h2 * B2 + in) % M2;

            if (j - i + 1 == length) {
                long key = h1 * M2 + h2;
                if (!map.containsKey(key)) {
                    map.put(key, 1);
                } else {
                    map.put(key, map.get(key) + 1);
                }

                // str = str.substring(...) ki jagah: nums[i] ko hash se nikalo
                long out = nums[i] + OFF;
                h1 = ((h1 - out % M1 * p1) % M1 + M1) % M1;
                h2 = ((h2 - out % M2 * p2) % M2 + M2) % M2;
                i++;
            }
            j++;
        }

        for (int freq : map.values()) {
            if (freq == 1) {
                return true;
            }
        }
        return false;
    }
    int helper(int[] nums,int low,int high){
        int ans=0;
        while(low<=high){
        int mid=(low+high)/2;
          if(solve(nums,mid)==true) {
            ans=mid;
            high=mid-1;
          }else{
            low=mid+1;
          }
        }
        return ans;
    }
    public int smallestUniqueSubarray(int[] nums) {
        int n=nums.length;
     return    helper(nums,1,n);
    }
}