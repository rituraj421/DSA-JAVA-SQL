package MATH;

public class countNumberOfDigits {

    // logarithmic approach
    static int countDigits(int n){
        return (int)(Math.log10(n)+1);
    }
    public static void main(String[] args){
        int n = 1234;
        int count = 0;
        while(n!=0){
            // int digit = n % 10;
            n = n/10;
            count++;
        }
        System.out.println(count);
        System.out.println(countDigits(1234));
    }
}
