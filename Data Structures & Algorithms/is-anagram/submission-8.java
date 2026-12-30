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

        for(int i =0; i < t.length(); i++){
            if(s1.keySet().contains(t.charAt(i))){
                int v = s1.get(t.charAt(i));
                v--;
                if(v == 0){
                    s1.remove(t.charAt(i));
                }else{
                    s1.put(t.charAt(i), v);
                }
            }else{
                return false;
            }
        }

        if(s1.size() == 0){
            return true;
        }
        return false;
    }
}