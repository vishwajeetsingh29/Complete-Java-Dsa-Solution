package Practice;

import java.util.*;
public class greeting {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a =input.nextInt();
        switch (a) {
            case 1:System.out.println("Hello");
             break;
             case 2:System.out.println("Namaste"); break;
             case 3:System.out.println("Bonjour"); break;
        
            default:System.out.println("Invalid Button");
            input.close();
        }

    }
}
