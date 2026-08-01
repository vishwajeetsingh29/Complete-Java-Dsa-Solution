package exam;

class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}

public class UserdefindExceptiondemo {
    public static void main(String[] args) {
        try {
            int age = 15;
            if (age < 18)
                throw new MyException("Age must be 18 or above");
            else
                System.out.println("Eligible to vote");
        } 
        catch (MyException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}