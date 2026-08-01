package DSA.BinarySearch.root;
import java.util.*;
public class nth_Root {
    public static long power(int mid,int n,int m){
        long ans=1;
        for(int i=1;i<=n;i++){
            ans*=mid;
            if(ans>m){
                return 2;
            }
        }
        if(ans==m){
            return 1;
        }
        return 0;
         
    }
    public static int NthRoot(int n,int m){
        int low =1;
        int high=m;
        while(low<=high){
            int mid=low+(high-low)/2;
            long result=power(mid,n,m);
            if(result==1){
                return mid;
            }else if(result==0){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt(); 
        System.out.println(NthRoot(n, m));
    }
}
