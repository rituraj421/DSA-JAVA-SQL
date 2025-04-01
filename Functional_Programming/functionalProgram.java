package Functional_Programming;

import java.util.List;

public class functionalProgram {
    public static void printList(List<Integer> number) {
        // normal structured approach
        for (int num : number) {
            System.out.print(num+",");
        }
        System.out.println();
        // functional approach
        System.out.println("Functional approach");
        number.stream().forEach(functionalProgram::print);
    }

    // method
    private static void print(int number){
        System.out.print(number+",");
    }

    public static void main(String[] args) {
        printList(List.of(2, 4, 1, 5, 7, 3, 4, 7, 5, 4, 3));

        
    }
}
