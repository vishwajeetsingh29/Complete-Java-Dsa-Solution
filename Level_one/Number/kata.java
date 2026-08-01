package Level_one.Number;

public class kata {
  
  public static boolean zeroFuel(double distanceToPump, double mpg, double fuelLeft) {
    // Your code here!
  
    double max = mpg*fuelLeft;
    if(max>=distanceToPump){
      return true;
    }
    else{
      return false;
    }
  }
  
}