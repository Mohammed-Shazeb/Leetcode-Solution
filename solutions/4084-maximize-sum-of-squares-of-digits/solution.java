class Solution {
    public String maxSumOfSquares(int num, int sum) {
        /*
        17 -> 17/2 -> 9,8
        sum < 10 & num > 1 then take the first digit and add count = mum-1 then res string will be sum.append NO of zeros or add count
        sum >= 10 & num < 1 return ""
        then do the mid approach find the mid take that no first which has more no from the mid app which half have more nos 
        then append that no in to the res

        
        */

        StringBuilder res = new StringBuilder();

        if (sum > 9 * num) return "";

        while (num > 1) {
            if (sum > 9) {
                res.append(9);
                sum -= 9;
            } else if (sum > 0 && sum <= 9) {
                res.append(sum);
                sum = 0;
            } else {
                res.append(0);
            }

            num--;
        }

        res.append(sum);

        return res.toString();
    }
}

