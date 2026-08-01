package Arrays.insertion;

public class atbenginning {
    public static void main(String[] args) {
        
    //create a array
    int arr[]= new int[6];
    arr[0]=10;
    arr[1]=20;
    arr[2]=30;
    arr[3]=40;
    arr[4]=50;
    //insert a new value
    int n=5;//element count
    int newvalue=5;
    for(int i=n;i>0;i--){
        arr[i]=arr[i-1];
    }
    arr[0]=newvalue;
    n++;
    for(int j=0;j<n;j++){
        System.out.print(arr[j] + " ");
    }

    }
}

