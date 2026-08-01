package DSA.recursion.basic;

public class recur {
    static void function(int n){
          //base case
       if(n==0){
        return;
    }
    System.out.println(n);

    //recursive call
    function(n-1);



    } 
    public static void main(String[] args) {
        int n=5;

        //start recursion
        function(n);
    }


  
}
