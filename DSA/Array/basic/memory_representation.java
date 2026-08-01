package DSA.Array.basic;

public class memory_representation {
    public static void main(String[] args) {
         int arr[];
         arr=new int[5];
         arr[0]=10;
         arr[1]=20;
         arr[2]=290;
         arr[3]=68;
         arr[4]=90;
         int []two=arr;
         two[2]=590;
         for(int i=0;i<two.length;i++){
            System.out.println(two[i]);
         }
    }
}
