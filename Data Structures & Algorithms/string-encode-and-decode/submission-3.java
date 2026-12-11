class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            int len = str.length();
            String st = String.valueOf(len);
            sb.append(st);
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        // System.out.println(" encoded string is " + str);
        List<String> list = new ArrayList<>();
        int j = 0, i = 0;
        int len = 0;
        String st = "";
        while (i < str.length()) {
            if (str.charAt(i) == '#') {
                len = Integer.parseInt(str.substring(j, i));
                // System.out.println("length is " + len);
                st = str.substring(i + 1, i + len + 1);
                list.add(st);
                j = i + len + 1;
                i = i + len + 1;
            } else {
                i++;
            }
        }
        return list;
    }
}
