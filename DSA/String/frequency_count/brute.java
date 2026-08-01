package DSA.String.frequency_count;
import java.util.*;
public class brute {
    public static String frequency_count(String s){
    HashMap<Character,Integer> map=new HashMap<>();
    for(int i =0; i<s.length();i++){
        char ch=s.charAt(i);
    if(map.containsKey(ch)){
        map.put(ch, map.get(ch)+1);
    }
    else{
        map.put(ch,1);
    }
}

  
     List<Map.Entry<Character,Integer>> list=new ArrayList<>(); 
        list.addAll(map.entrySet());
         list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

         StringBuilder sb=new StringBuilder();
         for(Map.Entry<Character,Integer>entry:list){
            char character=entry.getKey();
            int frequency=entry.getValue();
            for(int i=0;i<frequency;i++){
                sb.append(character);
            }
         }
         return sb.toString();
     }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(frequency_count(s));
    }
    }