class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer>mapWindow = new HashMap<>();
        HashMap<Character,Integer>mapT= new HashMap<>();
        
        int min=Integer.MAX_VALUE;
        int start=0;
        for(int i=0;i<t.length();i++)
        {
            mapT.put(t.charAt(i),mapT.getOrDefault(t.charAt(i),0)+1);
        }
        int formed =0;
        int required = mapT.size();
        int left =0;
        for(int right =0;right<s.length();right++)
        {
              mapWindow.put(s.charAt(right),mapWindow.getOrDefault(s.charAt(right),0)+1);
              char ch = s.charAt(right);
              if(mapT.containsKey(s.charAt(right))&& mapWindow.get(ch).intValue() == mapT.get(ch).intValue())
                {
                    formed++;
                }
                while(formed == required)
                {
                     if(min>right-left+1)
                 {
                    min = right-left+1;
                    start = left;
                 }
                if(mapT.containsKey(s.charAt(left))&& mapWindow.get(s.charAt(left)).intValue() == mapT.get(s.charAt(left)).intValue())
                {
                    formed--;
                }

                
            
                mapWindow.put(s.charAt(left),mapWindow.get(s.charAt(left))-1);
                
                left++;
              }
             
        }
        if(min == Integer.MAX_VALUE)
        {
            return "";
        }
        return s.substring(start , start+min);



        }
        
    
}