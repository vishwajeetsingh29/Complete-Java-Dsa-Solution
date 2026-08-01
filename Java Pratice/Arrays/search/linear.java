package Arrays.search;

public class linear {
    public static void main(String[] args) {
        int arr[]={12,45,78,90,70};
        int element=70;
        for(int i=0;i<=arr.length-1;i++)
            if (arr[i]==element) {
                System.out.println("element found at " +i+":" +"position " + arr[i]);
                
            }
    }
    
}
