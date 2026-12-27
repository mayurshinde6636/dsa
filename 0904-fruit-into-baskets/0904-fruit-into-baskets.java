class Solution {
    public int totalFruit(int[] fruits) {
        int left=0;
        int max=-1;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int right=0;right<fruits.length;right++)
        {
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);

            while(map.size()>2)
            {
                int fruitleft=fruits[left];
                map.put(fruitleft,map.get(fruitleft)-1);

                if(map.get(fruitleft)==0)
                {
                    map.remove(fruitleft);
                }
                left++;


            }
           max=Math.max(max,right-left+1);

        }
        return max;
        
    }
}