
        class Solution {
    public boolean wordPattern(String pattern, String s) {

      String [] arr=s.split(" ");
      if(pattern.length()!=arr.length)
      {
        return false;
      }
      HashMap<Character,String> hm1=new HashMap<>();
      HashMap<String,Character>hm2=new HashMap<>();

      for(int i=0;i<pattern.length();i++)

      {
        char ch=pattern.charAt(i);
        if(hm1.containsKey(ch) && !hm1.get(ch).equals(arr[i]))
        {
            return false;
        }
        if(hm2.containsKey(arr[i]) && hm2.get(arr[i])!=ch)
        {
            return false;
        }
        else{
            hm1.put(ch,arr[i]);
            hm2.put(arr[i],ch);
        }
      }
      return true;
    }
  
}