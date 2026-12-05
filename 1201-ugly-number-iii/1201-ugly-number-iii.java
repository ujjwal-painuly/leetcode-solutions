class Solution {
  public long gcd(long a, long b) {
    if (b == 0) return a;
    return gcd(b, a % b);
}

public long lcm(long a, long b) {
    return (a / gcd(a, b)) * b;
}
  long helper(long mid, long a, long b, long c) {
        long count=0;
        count+=mid/a+mid/b+mid/c;
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ca=lcm(c,a);
      count -= mid / ab;
      count -= mid / bc;
      count -= mid / ca;
        count += mid / lcm(a, lcm(b, c));


        return count;

     }
    public int nthUglyNumber(int n, int a, int b, int c) {
     long low = 1;
long high = 2000000000L;
long ans = 0;

        while(low<=high){
           long mid = low + (high - low) / 2;
            if(helper(mid,a,b,c)>=n){
                high=mid-1;
             ans=mid;
            }else{
                low=mid+1;
            }
        }
        return (int)ans;
    }
}