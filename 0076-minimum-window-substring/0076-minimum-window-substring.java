class Solution {
    public String minWindow(String s, String t) {
        int m = s.length(), n = t.length();
        if(n == 0 || m < n) return "";
        Map<Character, Integer> map = new HashMap<>();
        for(int k = 0; k < n; k++){
            char ch = t.charAt(k);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int i = 0, j = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int startIndex = -1;
        while(j < m){
            char c = s.charAt(j);
            if(map.containsKey(c)){
                int freq = map.get(c);
                if(freq > 0) count++;
                map.put(c, freq-1);
            }
            while(count == n){
                int len = j - i + 1;
                if(len < minLen){
                    minLen = len;
                    startIndex = i;
                }
                char left = s.charAt(i);
                if(map.containsKey(left)){
                    int freq  = map.get(left);
                    map.put(left, freq+1);
                    if(freq >= 0) count--;
                }
                i++;
            }
            j++;
        }
        return startIndex == -1 ? "" : s.substring(startIndex, startIndex+minLen);
    }
}