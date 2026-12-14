package MATH;

public class countNumberOfOddDigits {
    public static void main(String[] args){
        int n = 123456789;
        int count = 0;
        while(n!=0){
            int digit = n%10;
            if(digit%2!=0){
                count++;
            }
            n = n/10;
        }
        System.out.println("Number of odd digits in " + n + " is : " + count);
    }
}
