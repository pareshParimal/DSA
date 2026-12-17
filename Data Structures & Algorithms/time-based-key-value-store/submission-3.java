class TimeMap {
    Map<String, TreeMap<Integer, String>> map;
    Map<String, List<Integer>> listMap;
    public TimeMap() {
        map = new HashMap<>();
        listMap = new HashMap<>();
    }
    public void set(String key, String value, int timestamp) {
        TreeMap<Integer, String> innerMap = map.getOrDefault(key, new TreeMap<>());
        innerMap.put(timestamp, value);
        map.put(key, innerMap);
        List<Integer> list = listMap.getOrDefault(key, new ArrayList<>());
        list.add(timestamp);
        listMap.put(key, list);
    }
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }
        TreeMap<Integer, String> innerMap = map.get(key);
        int st = 0;
        List<Integer> list = listMap.get(key);
        int en = list.size() - 1;
        int mid = 0;
        int ind = -1;
        int flag = 0;

        // for (int num : list) {
        //     System.out.println("num in list is " + num);
        // }

       // System.out.println("came here for " + timestamp);

        while (st <= en) {
            mid = st + (en - st) / 2;
            int temp = list.get(mid);
            if (temp == timestamp) {
                return innerMap.get(timestamp);
            }
            if (temp > timestamp) {
                en = mid - 1;
            } else {
                ind = mid;
                st = mid + 1;
            }
        }

        if(ind==-1){
            return "";
        }

        //System.out.println(" ind is "+ ind);

        //System.out.println(" list val at ind is "+ list.get(ind));

        return innerMap.get(list.get(ind));
    }
}
