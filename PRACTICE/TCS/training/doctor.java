package PRACTICE.TCS.training;

import java.util.*;

public class doctor {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Doctor[] dr = new Doctor[n];
        for (int i = 0; i < dr.length; i++) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double salary = sc.nextDouble();
            int age = sc.nextInt();
            sc.nextLine();

            dr[i] = new Doctor(id, name, salary, age);
        }
        String nam = sc.nextLine();

        Doctor d = searchDoctorByName(dr, nam);
        if (d != null) {
            System.out.println("id-" + d.getId());
            System.out.println("name-" + d.getName());
            System.out.println("salary-" + d.getSalary());
            System.out.println("age-" + d.getAge());
        } else {
            System.out.println("No Doctor found with mentioned attribute.");
        }
        sc.close();
    }

    // method;
    public static Doctor searchDoctorByName(Doctor[] dr, String nam) {
        Doctor d = null;
        for (int i = 0; i < dr.length; i++) {
            if (nam.equals(dr[i].getName())) {
                d = dr[i];
            }
        }
        return d;
    }
}

class Doctor {
    int id;
    String name;
    double salary;
    int age;

    public Doctor(int id, String name, double salary, int age) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }
}
