package Arrays.Questions;

public class reverse {
    public static void main(String[] args) {
        int arr []={10,20,30,40,50,60};
        int n = arr.length;
        System.out.println("Array elements:");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        } 
        System.out.println("\n\nArray in reverse order:");
        for(int i=n-1;i>=0;i--){
            System.out.println(arr[i]+" " +i);
        }
    }
    
}
