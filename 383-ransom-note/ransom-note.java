class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer>a  = new HashMap<>();
        HashMap<Character,Integer>b = new HashMap<>();
        for(int i=0;i<ransomNote.length();i++)
        {
            a.put(ransomNote.charAt(i),a.getOrDefault(ransomNote.charAt(i),0)+1);
        }
         for(int i=0;i<magazine.length();i++)
        {
            b.put(magazine.charAt(i),b.getOrDefault(magazine.charAt(i),0)+1);
        }
        for(char ch : a.keySet())
        {
            if(a.get(ch)>b.getOrDefault(ch,0))
            {
                return false;
            }
        }
        return true;
    }
}