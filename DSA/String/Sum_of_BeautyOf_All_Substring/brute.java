package DSA.String.Sum_of_BeautyOf_All_Substring;
import java.util.*;

import DSA.BinarySearch.bitonic_Array.search_element;
public class brute {
    public  static int beautysum(String s){
        int n=s.length();
        int sum=0;
        for(int i=0;i<n;i++){
             int []freq=new int[26];
            for(int j=i;j<n;j++){
               char ch=s.charAt(j);
               freq[s.charAt(j)-'a']++;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(beautysum(s));
    }
    
}
