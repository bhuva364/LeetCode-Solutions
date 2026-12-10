class Solution {
    public int maxVowels(String s, int k) {
       int count=0;
       int n=s.length();
       for(int i=0;i<k;i++){
        if(isvowel(s.charAt(i))){
            count++;
        }
       }
       int maxcount=count;
       for(int i=k;i<n;i++){
        if(isvowel(s.charAt(i))){
            count++;
        }
        if(isvowel(s.charAt(i-k))){
            count--;
        }
        if(maxcount<count){
            maxcount=count;
        }
        
       } 
       return maxcount;
    }
       private boolean isvowel(char c){
        return c=='a'|| c=='e'|| c=='i'|| c=='o'|| c=='u';
       }
}