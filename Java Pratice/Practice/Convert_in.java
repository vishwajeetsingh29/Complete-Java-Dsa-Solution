package Practice;

import java.util.Scanner;
public class Convert_in{
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
int iplno = input.nextInt();
System.out.println(Integer.toOctalString(iplno) + '\n' + Integer.toHexString(iplno));
input.close();
}

}
