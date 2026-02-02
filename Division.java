public class Division {

    int num1;
    int num2;

    // Constructor
    Division(int a, int b) {
        num1 = a;
        num2 = b;
    }


    void divide() {
        try {
            int result = num1 / num2;  
            System.out.println("Division Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: Cannot divide by zero.");
        }
    }
}

