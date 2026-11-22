// class Solution {
//     public boolean checkString(String s) {
//         int countA = 0;

//         for (int i = 0; i < s.length(); i++) {
//             if (s.charAt(i) == 'a') {
//                 countA++;
//             }
//         }

//         for (int i = 0; i < countA; i++) {
//             if (s.charAt(i) != 'a') {
//                 return false;
//             }
//         }

//         return true;
//     }
// }



class Solution {
    public boolean checkString(String s) {
        int countB = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == 'b') {
                countB++;
            } 
            else if (countB > 0) {
                return false;
            }
        }

        return true;
    }
}

