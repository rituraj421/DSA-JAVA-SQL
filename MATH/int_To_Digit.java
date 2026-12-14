package MATH;

public class int_To_Digit {
    public static void main(String[] args) {

        // num to its digits
        int n = 1234;
        int count = 0;
        while( n != 0){
            int digit = n % 10;
            count++;
            n = n/10;
        }
    }
}
