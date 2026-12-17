class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> mapS= new HashMap<Character,Integer>();
        for(int i=0;i<s.length();i++){
            mapS.put(s.charAt(i),mapS.getOrDefault(s.charAt(i),0)+1);
        }


        Map<Character,Integer> mapT= new HashMap<Character,Integer>();
        for(int i=0;i<t.length();i++){
            mapT.put(t.charAt(i),mapT.getOrDefault(t.charAt(i),0)+1);
        }


        return mapS.equals(mapT);
    }
}
