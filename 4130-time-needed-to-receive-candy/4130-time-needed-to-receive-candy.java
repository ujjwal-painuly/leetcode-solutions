class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        numChildren++;
        int time = 0;

        while (true) {
            int c = 12;

            if (4 <= numAdults) {
                numAdults -= 4;
                c -= 4;
            } else {
                c -= numAdults;
                numAdults = 0;
            }

            if (8 <= numChildren) {
                numChildren -= 8;
                c -= 8;
            } else {
                c -= numChildren;
                numChildren = 0;
            }

            if (numChildren == 0) {
                return time;
            }

            if (c > 0) {
                int extra = Math.min(c, numAdults);
                numAdults -= extra;
                c -= extra;
            }

            if (c > 0) {
                numChildren -= Math.min(c, numChildren);
            }

            if (numChildren == 0) {
                return time;
            }

            time += 5;
        }
    }
}