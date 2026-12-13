class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> hs = new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            hs.put(ransomNote.charAt(i),hs.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            char ch = magazine.charAt(i);
            if(hs.containsKey(ch)){
                hs.put(ch,hs.get(ch)-1);
                if(hs.get(ch)==0){
                    hs.remove(ch);
                }
            }
        }
        return hs.size()==0;
    }
}