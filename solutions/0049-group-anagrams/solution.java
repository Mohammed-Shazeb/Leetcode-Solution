class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);

            String key = new String(arr);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }   

        List<List<String>> res = new ArrayList<>();
        for (String key : map.keySet()) {
            List<String> list = new ArrayList<>(map.get(key));
            res.add(list);
        }
        return res;
    }
}
