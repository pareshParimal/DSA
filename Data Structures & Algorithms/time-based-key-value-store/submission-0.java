class TimeMap {
    Map<String, TreeMap<Integer, String>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    public void set(String key, String value, int timestamp) {
        TreeMap<Integer, String> innerMap = map.getOrDefault(key, new TreeMap<>());
        innerMap.put(timestamp, value);
        map.put(key, innerMap);
    }
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }
        TreeMap<Integer, String> innerMap = map.get(key);
        String res = "";
        for (Map.Entry<Integer, String> entry : innerMap.entrySet()) {
            if (entry.getKey() > timestamp) {
                return res;
            }
            res = entry.getValue();
        }
        return res;
    }
}
