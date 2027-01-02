class Solution {
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty() || s.length() < t.length())
            return "";
        Map<Character, Integer> res = new HashMap<>();
        for (char c : t.toCharArray()) {
            res.put(c, res.getOrDefault(c, 0) + 1);
        }
        int low = 0, diff = Integer.MAX_VALUE, matched = 0, minstart = 0;
        for (int high = 0; high < s.length(); high++) {
            char right = s.charAt(high);
            if (res.containsKey(right)) {
                res.put(right, res.get(right) - 1);
                if (res.get(right) >= 0)
                    matched++;
            }
            while (matched == t.length()) {
                int len = high - low + 1;
                if (len < diff) {
                    diff = len;
                    minstart = low;
                }
                char left = s.charAt(low);
                if (res.containsKey(left)) {
                    res.put(left, res.get(left) + 1);
                    if (res.get(left) > 0)
                        matched--;
                }
                low++;
            }
        }
        return diff == Integer.MAX_VALUE ? "" : s.substring(minstart, minstart + diff);
    }
}