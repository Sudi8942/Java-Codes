import java.util.*;

public class LongestSubstring {

    public static void main(String[] args) {
        
        ArrayList<Character> List=new ArrayList<Character>();
        String str="abcdabcbb";
        int max=0;
        int start=0,end=0;

        while(start<str.length()-1)
        {
            if(List.contains(str.charAt(end))==false)
            {
                List.add(str.charAt(end));
                end++;
                max=Math.max(max,List.size());
            }
            else{
                List.remove(Character.valueOf(str.charAt(start)));
                start++;

            }
        }
        System.out.println("Max substring length="+max);
    }
    
}
