package DSA.Array.Consecutive_seq;

import java.util.Scanner;

public class bruteaproach {
      private boolean linearsearch(int []a, int nums){
        int n=a.length;
        for(int i=0;i<n;i++){
            if(a[i]==nums)
                return true;
        }
        return false;
            
        }
        public int longestconsecutive(int []arr){
            if(arr.length==0){
                return 0;
            }
            int n=arr.length;
            int longest=1;
            for(int i=0;i<n;i++){
                int x=arr[i];
                int cnt=1;
            while (linearsearch(arr,x+1)==true){
                x+=1;
                cnt+=1;

            }
            longest=Math.max(longest, cnt);
            }
            return longest;
        }
 
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];

        bruteaproach  bruteaproach=new bruteaproach();
        int ans= bruteaproach.longestconsecutive(arr);
        System.out.println(ans);

    }
}
