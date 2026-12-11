class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();

        for (String str : strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            // mp.getOrDefault(key, new ArrayList<>()).add(str);
            mp.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        List<List<String>> res = new ArrayList<>();
        for (String key : mp.keySet()) {
            res.add(mp.get(key));
        }
        return res;
    }
}
