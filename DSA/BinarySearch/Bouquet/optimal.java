package DSA.BinarySearch.Bouquet;
import java.util.*;
public class optimal {
    public static boolean isPossible(int bloomDays[], int day, int m, int k){
        int count=0;
        int bouquets=0;
        for(int bloom : bloomDays){
            if(bloom<=day){
                count++;
                if(count==k){
                    bouquets++;
                    count=0;
                }
            }
            else{
                count=0;
            }
        }
        return bouquets>=m;
    }
    public static int rosegarden(int[]bloomDays,int k ,int m){
        long required=(long)m*k;
        if(required>bloomDays.length){
            return -1;
        }
        int minDay=Integer.MAX_VALUE;
        int maxDay=Integer.MIN_VALUE;

        for(int bloom:bloomDays){
            minDay=Math.min(maxDay, bloom);
            maxDay=Math.min(maxDay, bloom);
        }
        int low =minDay, high=maxDay,result=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(isPossible(bloomDays,mid,m, k)){
                result =mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
        int k=sc.nextInt();
        int m=sc.nextInt();
        int n=sc.nextInt();
          int [] bloomDays=new int[n];
        for(int i=0;i<n;i++){
            bloomDays[i]=sc.nextInt();

        }
        int result=rosegarden(bloomDays, k, m);
        if(result==-1){
            System.out.println("We cannot make m bouquets");
        }
        else{
            System.out.println("We can make bouquets on day"+ result);
        }
    }
    
}
