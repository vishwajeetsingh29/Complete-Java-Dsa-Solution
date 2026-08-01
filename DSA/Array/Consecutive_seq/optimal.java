package DSA.Array.Consecutive_seq;
import java.util.*;
public class optimal {
    public int longestconsecutive(int []nums){
        HashSet<Integer>set=new HashSet<>();
        //add all numbers
        for(int num:nums){
        set.add(num);
    }
    int longest=0;
    for(int num:set){
        if(!set.contains(num-1)){
            int current =num;
            int count=1;
            while(set.contains(current+1)){
                current++;
                count++;
            }
            longest=Math.max(longest,count);
        }
    }
    return longest;
}
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int n=input.nextInt();
    int num[]=new int [n];
    for(int i=0;i<n;i++){
        num[i]=input.nextInt();
    }
    optimal obj=new optimal();
    int ans=obj.longestconsecutive(num);
    System.out.println(ans);
}
}
