
class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        
        int adults = numAdults;
        int children = numChildren + 1; // Bob ko bhi include kiya
        
        int time = 0;
        
        while (true) {
            
            // Initially 4 candies adults ko aur 8 children ko
            int adultCandy = Math.min(adults, 4);
            int childCandy = Math.min(children, 8);
            
            // Unused candies transfer karenge
            int remaining = 12 - adultCandy - childCandy;
            
            // Adults ko extra candies
            int extraAdults = Math.min(adults - adultCandy, remaining);
            adultCandy += extraAdults;
            remaining -= extraAdults;
            
            // Children ko remaining candies
            int extraChildren = Math.min(children - childCandy, remaining);
            childCandy += extraChildren;
            
            // Bob ko candy mil gayi?
            if (childCandy == children) {
                return time;
            }
            
            adults -= adultCandy;
            children -= childCandy;
            
            time += 5;
        }
    }
}
