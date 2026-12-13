class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character,Integer> hs = new HashMap<>();
        HashMap<Character,Integer> required = new HashMap<>();
        int count = Integer.MAX_VALUE;
        required.put('b',1);
        required.put('a',1);
        required.put('l',2);
        required.put('o',2);
        required.put('n',1);
        for(int i=0;i<text.length();i++){
            hs.put(text.charAt(i),hs.getOrDefault(text.charAt(i),0)+1);
        }
        for(char ch:required.keySet()){
            int available = hs.getOrDefault(ch,0);
            int needed = required.get(ch);
            count = Math.min(count,available/needed);
        }
        return count;
    }
}