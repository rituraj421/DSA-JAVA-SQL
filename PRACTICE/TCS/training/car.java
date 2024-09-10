package PRACTICE.TCS.training;

import java.util.Scanner;

public class car {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        cr[] c = new cr[n];
        for (int i = 0; i < c.length; i++) {
            int id = sc.nextInt();
            sc.nextLine();
            String manuf = sc.nextLine();
            String model = sc.nextLine();
            double mileage = sc.nextDouble();

            c[i] = new cr(id, manuf, model, mileage);
        }

        int idd = sc.nextInt();

        cr a = findCarById(c, idd);
        if (a != null) {
            System.out.println("id " + a.getId());
            System.out.println("manufacturer " + a.getManuf());
            System.out.println("model " + a.getModel());
            System.out.println("mileage " + a.getMileage());
        }

        sc.close();
    }

    // mwthod
    public static cr findCarById(cr[] c, int idd) {
        cr a = null;
        for (int i = 0; i < c.length; i++) {
            if (idd == c[i].getId()) {
                a = c[i];
            }
        }
        return a;
    }
}

class cr {
    int id;
    String manuf;
    String model;
    double mileage;

    public cr(int id, String manuf, String model, double mileage) {
        this.id = id;
        this.manuf = manuf;
        this.model = model;
        this.mileage = mileage;
    }

    public int getId() {
        return id;
    }

    public String getManuf() {
        return manuf;
    }

    public String getModel() {
        return model;
    }

    public double getMileage() {
        return mileage;
    }
}
