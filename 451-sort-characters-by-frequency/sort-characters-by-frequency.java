class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer>map = new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        ArrayList<Character>list = new ArrayList<>(map.keySet());
        list.sort((a,b)->Integer.compare(map.get(b),map.get(a)));
        StringBuilder sb = new StringBuilder();
        for(char c : list)
        {
            for(int i=0;i<map.get(c);i++)
            {
                sb.append(c);

            }
        }
        return sb.toString();



        
    }
}