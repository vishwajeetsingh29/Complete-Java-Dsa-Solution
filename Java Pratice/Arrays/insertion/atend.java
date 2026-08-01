package Arrays.insertion;

public class atend {
    public static void main(String[] args) {
        //create array
        int arr[]=new int[6];
        //element insertion 
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        arr[4]=50; 
        //now element count is 5 so will tell our loop upto where  u hve to iterate
        int n=5;
        //now we will take one variable to insert value
        int newvalue=25;
      //loop to shift to add at 3rd
      for(int j=n;j>3;j--){
        arr[j]=arr[j-1];
      }

      arr[3]=newvalue;
      n++;
      //print the loop
      for(int i=0;i<n;i++){
        System.out.print(arr[i] + " ");
      }




    
    }
    
}
