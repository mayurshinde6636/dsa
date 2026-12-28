class Solution {

    public int characterReplacement(String s, int k) {
        int left=0;
        int max=0;
        int maxfreq=0;

        HashMap<Character,Integer> map=new HashMap<>();

        for(int right=0;right<s.length();right++)
        {
            char ch=s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);

            maxfreq=Math.max(maxfreq,map.get(s.charAt(right)));

            while((right-left+1)-maxfreq>k)
            {
                char charleft=s.charAt(left);
                map.put(charleft,map.get(charleft)-1);
                  left++;
            }
          
            max=Math.max(max,right-left+1);
        }
         //max=Math.max(max,right-left+1);
        return max;
    }
}