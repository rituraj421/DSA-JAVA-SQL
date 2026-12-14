package MATH;

public class reverseANumber {
    public static void main(String[] args){
        int n = 1234;
        int reverse = 0;
        while(n!=0){
            int rem = n%10;
            reverse = (reverse*10)+rem;
            n = n/10;
        }
        System.out.print(reverse);
    }
}
