class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length())
        {
            return false;
        }
        HashMap<Character,Character> hm=new HashMap<>();
        HashMap<Character,Character> hm2=new HashMap<>();

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            char ch2=t.charAt(i);

            if(hm.containsKey(ch) && hm.get(ch)!=ch2)
            {
                 return false;
            }
            if(hm2.containsKey(ch2) && hm2.get(ch2)!=ch)
            {
                return false;
            }
        
                hm.put(ch,ch2);
                hm2.put(ch2,ch);
            
        }
        return true;
        
    }
}