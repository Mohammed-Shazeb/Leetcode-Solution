class Solution {
    public String lexGreaterPermutation(String s, String target) {

        Map<Character, Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        // Store frequency
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Try to match target
        for (char ch : target.toCharArray()) {

            if (map.getOrDefault(ch, 0) > 0) {

                sb.append(ch);
                map.put(ch, map.get(ch) - 1);

            } else {

                // Try a greater character
                for (char c = (char) (ch + 1); c <= 'z'; c++) {

                    if (map.getOrDefault(c, 0) > 0) {

                        sb.append(c);
                        map.put(c, map.get(c) - 1);

                        // Add remaining characters
                        for (char x = 'a'; x <= 'z'; x++) {
                            while (map.getOrDefault(x, 0) > 0) {
                                sb.append(x);
                                map.put(x, map.get(x) - 1);
                            }
                        }

                        return sb.toString();
                    }
                }

                // No greater character found
                // Now we need to backtrack
                break;
            }
        }

        // Backtracking
        for (int i = sb.length() - 1; i >= 0; i--) {

            // Restore the character we previously used
            char prev = sb.charAt(i);
            map.put(prev, map.getOrDefault(prev, 0) + 1);

            // Target character at this position
            char ch = target.charAt(i);

            // Try to make this position greater
            for (char c = (char) (ch + 1); c <= 'z'; c++) {

                if (map.getOrDefault(c, 0) > 0) {

                    sb.setLength(i);
                    sb.append(c);

                    map.put(c, map.get(c) - 1);

                    // Add everything remaining in sorted order
                    for (char x = 'a'; x <= 'z'; x++) {
                        while (map.getOrDefault(x, 0) > 0) {
                            sb.append(x);
                            map.put(x, map.get(x) - 1);
                        }
                    }

                    return sb.toString();
                }
            }
        }

        return "";
    }
}
