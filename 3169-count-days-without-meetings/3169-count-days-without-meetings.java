class Solution {
    public int countDays(int days, int[][] meetings) {

        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);

        int freeDays = 0;
        int lastDay = 0;

        for (int i = 0; i < meetings.length; i++) {

            int start = meetings[i][0];
            int end = meetings[i][1];

            if (start > lastDay + 1) {
                freeDays += start - lastDay - 1;
            }

            lastDay = Math.max(lastDay, end);
        }

        freeDays += days - lastDay;

        return freeDays;
    }
}