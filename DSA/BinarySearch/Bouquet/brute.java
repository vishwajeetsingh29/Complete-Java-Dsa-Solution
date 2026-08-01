package DSA.BinarySearch.Bouquet;
import java.util.*;
public class brute {
    public boolean ispossible(int []bloomDays,int day,int m,int k){
        int count=0;
        int bouquets=0;

        for(int bloom:bloomDays){
            if(bloom<=day){
                count++;
                if(count==k){
                    bouquets++;
                    count=0;
                }
            }
            else{
                count= 0;
            }
        }
        return bouquets>=m;

    }
    public int minDaysToMakeBouqets(int[] bloomDays,int m, int k){
        long totalFlowers=(long)m*k;
        if(totalFlowers>bloomDays.length){
            return -1;
        }
        int min=Arrays.stream(bloomDays).min().getAsInt();
        int max=Arrays.stream(bloomDays).max().getAsInt();
        for(int day=min; day<=max;day++){
            if(ispossible(bloomDays,day,m,k)){
                return day;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] bloomDays = new int[n];
        for (int i = 0; i < n; i++) {
            bloomDays[i] = sc.nextInt();
        }
        brute garden = new brute();
        int result = garden.minDaysToMakeBouqets(bloomDays, m, k);
        if (result == -1) {
            System.out.println("We cannot make m bouquets.");
        } else {
            System.out.println("we can make bouquest on day " + result);
        }
    }
    
}
