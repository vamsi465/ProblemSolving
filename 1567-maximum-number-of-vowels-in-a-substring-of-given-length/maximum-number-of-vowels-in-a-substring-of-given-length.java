class Solution {
    boolean isVowel(char x) {
         if(x=='a'
        ||x=='e'
        ||x=='i'
        ||x=='o'
        ||x=='u') {
            return true;
        }
        return false;
    }
    public int maxVowels(String s, int k) {
        int cnt=0;
        int max=0;
       for(int i=0;i<k;i++) {
        if(isVowel(s.charAt(i))) {
            cnt++;
        }
       } 
       max=cnt;
       for(int i=k;i<s.length();i++) {
        if(max==k) {
            break;
        }
         if(isVowel(s.charAt(i-k))) {
            cnt--;
         }
         if(isVowel(s.charAt(i))) {
            cnt++;
        }
        max=Math.max(max,cnt);
       }
       return max;
    }
}