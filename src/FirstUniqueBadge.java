

import java.util.HashMap;

public class FirstUniqueBadge {
    public static char nonRepeatChar(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0 ;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for (int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(map.get(ch)==1){
                return ch;
            }
            else
                continue;
        }
        return '\0';
    }

    public static void main(String[] args) {
        String s = "AABBCDC";
        System.out.println(nonRepeatChar(s));
    }
}


//time complexity - O(n)
//hashmap and frequency array helps because it helps us count
// how many times a character appears without repeatedly scanning the entire thing
