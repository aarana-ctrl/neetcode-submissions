public class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> s1 = new HashMap<>();
        for(int i =0; i < s.length(); i++){
            if(s1.keySet().contains(s.charAt(i))){
                int v = s1.get(s.charAt(i));
                v++;
                s1.put(s.charAt(i), (v));
            }else{
                s1.put(s.charAt(i), 1);
            }
        }

        Map<Character, Integer> t1 = new HashMap<>();
        for(int i =0; i < t.length(); i++){
            if(t1.keySet().contains(t.charAt(i))){
                int v = t1.get(t.charAt(i));
                v++;
                t1.put(t.charAt(i), v);
            }else{
                t1.put(t.charAt(i), 1);
            }
        }

        for(char c : s1.keySet()){
            if(!t1.keySet().contains(c) || !s1.get(c).equals(t1.get(c))){
                System.out.println(c);
                return false;
            }
        }
        return true;
    }
}