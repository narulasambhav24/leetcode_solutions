class Solution {
    public int numberOfSubstrings(String s) {
    HashMap<Character, Integer> map = new HashMap<>();
    int n = s.length(), j = 0;
    int res = 0;
    for(int i = 0; i < n; i++){
        char ch = s.charAt(i);
        map.put(ch, map.getOrDefault(ch, 0)+1);
        while(map.size() == 3){
            res += n - i;
            char left = s.charAt(j);
            map.put(left, map.get(left)-1);
            if(map.get(left) == 0) map.remove(left);
            j++;
        }
    }
    return res;
    }
}