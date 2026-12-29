class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length())
        {
            return "";
        }
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch: t.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
     
        }
        int start=0;
        int left=0;
        int count=0;
        int min=Integer.MAX_VALUE;

        for(int right=0;right<s.length();right++)
        {
            char ch=s.charAt(right);
            if(map.containsKey(ch))
            {
                map.put(ch,map.get(ch)-1);

                if(map.get(ch)>=0)
                {
                    count++;
                }
            }
            while(count==t.length())
            {
                if(right-left+1<min)
                {
                    min=right-left+1;
                    start=left;
                }
                char leftchar=s.charAt(left);
                if(map.containsKey(leftchar))
                {
                    map.put(leftchar,map.get(leftchar)+1);

                    if(map.get(leftchar)>0)
                    {
                        count--;
                    }
                }
                left++;
            }
        }  
        if(min==Integer.MAX_VALUE)
        {
            return "";
        } 
        return s.substring(start,start+min);  
    }
}