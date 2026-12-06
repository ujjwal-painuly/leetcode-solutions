class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;

        while (true) {
            int candies = 12;

            if (numAdults >= 4) {
                candies -= 4;
                numAdults -= 4;
            } else {
                candies -= numAdults;
                numAdults = 0;
            }

            if (numChildren >= candies) {
                numChildren -= candies;
            } else {
                return time;
            }

            time += 5;
        }
    }
}