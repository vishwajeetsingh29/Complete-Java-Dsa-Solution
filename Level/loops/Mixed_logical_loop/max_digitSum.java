package Level.loops.Mixed_logical_loop;
import java.util.*;
public class max_digitSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int maxSum=-1;
        int numberwithmaxsum=1;
        for(int i=1;i<=n;i++){
            int sum=digitSum(i);
            if(sum>maxSum){
                maxSum=sum;
                numberwithmaxsum=i;
            }
        }
        System.out.println("Number with max digit sum:"+numberwithmaxsum);
        System.out.println("Max digit sum:"+maxSum);

    }
    public static int digitSum(int num){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
    
}
