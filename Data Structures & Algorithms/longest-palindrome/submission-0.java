class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> hs = new HashMap<>();
        int count=0;
        boolean odd=false;
        for(int i=0;i<s.length();i++){
            hs.put(s.charAt(i),hs.getOrDefault(s.charAt(i),0)+1);
        }
        for(char ch:hs.keySet()){
            int val = hs.get(ch);
            if(val%2!=0){
                odd=true;
            }
            count+=(val/2)*2;
        }
        if(odd){
            count++;
        }
        return count;
    }
}