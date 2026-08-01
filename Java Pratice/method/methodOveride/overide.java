package method.methodOveride;

class Addition {
    int add(int a , int b) {  
        System.out.println("Addition of two numbers a and b:");
        return a + b;
    }
}

class Subtraction extends Addition {
    int sub(int a , int b) {   // ✅ another method
        System.out.println("Subtraction of two numbers a and b:");
        return a - b;
    }

    public static void main(String[] args) {
        Subtraction obj = new Subtraction();

        int result1 = obj.add(10, 20);
        System.out.println("Result: " + result1);

        int result2 = obj.sub(20, 10);
        System.out.println("Result: " + result2);
    }
}
