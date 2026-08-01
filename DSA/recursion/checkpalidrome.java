package DSA.recursion;

public class checkpalidrome {
    public static boolean ispalidrome(String str, int left, int right){

        // Base case
        if(left >= right){
            return true;
        }
        if(str.charAt(left) !=str.charAt(right)){
            return false;
           
        }
         return ispalidrome(str, left +1, right-1);
        
    }
    public static void main(String[] args) {
        String str = "racecar";
        System.out.println(ispalidrome(str, 0, str.length()-1));
    }
}
