
class Solution {
    public int countDaysTogether(String arriveAlice, String leaveAlice,
                                 String arriveBob, String leaveBob) {

        int[] days = {31, 28, 31, 30, 31, 30,
                      31, 31, 30, 31, 30, 31};

        int a1 = convertToDays(arriveAlice, days);
        int a2 = convertToDays(leaveAlice, days);
        int b1 = convertToDays(arriveBob, days);
        int b2 = convertToDays(leaveBob, days);

        int start = Math.max(a1, b1);
        int end = Math.min(a2, b2);

        if (start > end) {
            return 0;
        }

        return end - start + 1;
    }

    private int convertToDays(String date, int[] days) {
        int month = Integer.parseInt(date.substring(0, 2));
        int day = Integer.parseInt(date.substring(3, 5));

        int total = day;

        for (int i = 0; i < month - 1; i++) {
            total += days[i];
        }

        return total;
    }
}

