package Search.binary_search;

public class binary {
  public static void main(String[] args) {

  int arr[]= new int[6];

    arr[0]=5;
    arr[1]=10;
    arr[2]=20;
    arr[3]=30;
    arr[4]=40;
    arr[5]=50;
    int left,right,mid;
    int target=50;
    left=0;
    right=arr.length-1;

    for(int i =0;i<arr.length;i++){
    if(left>right){
     break;
    }
        mid=(left+right)/2;

    if(arr[mid]==target){
        System.out.println("Found at index:" + mid);
        return;
    }
     else if(arr[mid]<target){
     left=mid+1;
    }
    else{
        right=mid-1;
    }
    
    }
    System.out.print("Not found");
  }
}
