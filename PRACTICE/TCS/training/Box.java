package PRACTICE.TCS.training;

import java.util.Scanner;

public class Box {
    public static void main(String[] args) {
        // create class java class box which contains int name, String name, double qty,
        // and find the avg qty of box,
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Bx[] b = new Bx[n];
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double qty = sc.nextDouble();

            b[i] = new Bx(id, name, qty);
        }
        // method
        double avg = avgQty(b);
        System.out.println(avg);

        sc.close();

    }

    // method
    public static double avgQty(Bx[] b) {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < b.length; i++) {
            sum += b[i].getQty();
            count++;
        }
        double avg = sum / count;
        return avg;

    }
}

class Bx {
    int id;
    String name;
    double qty;

    public Bx(int id, String name, double qty) {
        this.id = id;
        this.name = name;
        this.qty = qty;
    }

    // getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getQty() {
        return qty;
    }
}
