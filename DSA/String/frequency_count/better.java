package DSA.String.frequency_count;
import java.util.*;
public class better {
    public static String frequcenycount (String s){
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
           if(map.containsKey(c)){
            map.put(c, map.get(c)+1);
            }else{
                map.put(c, 1);
            }
        }
        List<Character>[] buckets=new ArrayList[s.length()+1];
        for(Map.Entry<Character,Integer>entry: map.entrySet()){
            char character=entry.getKey();
            int frequency=entry.getValue();
        
        if(buckets[frequency]==null){
            buckets[frequency]=new ArrayList<>();
        }
        buckets[frequency].add(character);
    }
     StringBuilder sb=new StringBuilder();
        for(int i=buckets.length-1;i>=0; i--){
            if(buckets[i]!=null){
                for(char ch: buckets[i]){
                    for(int j=0;j<i;j++){
                        sb.append(ch);
                    }
                }
            }
        }
return sb.toString();
    }
    public static void main(String[] args) {
        Scanner object =new Scanner(System.in);
        String s=object.nextLine();
        System.out.print(frequcenycount(s));
    }
    
    
}                                                                                                                                          
