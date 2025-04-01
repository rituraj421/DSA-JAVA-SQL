package PRACTICE.TCS.training;

import java.util.*;

public class salesTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SalesMan> sm = new ArrayList<>();
        boolean flag = true;
        while (flag) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            int salary = sc.nextInt();
            sc.nextLine();
            int bonus = sc.nextInt();
            sc.nextLine();
            int salesDone = sc.nextInt();
            sc.nextLine();
            String str = sc.nextLine();
            if (str.equalsIgnoreCase("f")) {
                flag = false;
            }
            sm.add(new SalesMan(id, name, salary, bonus, salesDone));
        }
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            BonusTracker.simulateBonus(sm, sm.get(i).getsId(), arr[i]);
            BonusTracker.displaySalesManStats(sm.get(i));
        }
        sc.close();
    }
}

class SalesMan {
    int sId;
    String sName;
    int salary;
    int bonus;
    int salesDone;

    SalesMan(int sId, String sName, int salary, int bonus, int salesDone) {
        this.bonus = bonus;
        this.sId = sId;
        this.sName = sName;
        this.salary = salary;
        this.salesDone = salesDone;
    }

    // getters
    public int getBonus() {
        return bonus;
    }

    public int getSalary() {
        return salary;
    }

    public int getSalesDone() {
        return salesDone;
    }

    public int getsId() {
        return sId;
    }

    public String getsName() {
        return sName;
    }

    // setters
    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setSalesDone(int salesDone) {
        this.salesDone = salesDone;
    }

    public void setsId(int sId) {
        this.sId = sId;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }
}

class BonusTracker {
    static void addBonus(SalesMan sm, int salesDone) {
        int a = (salesDone / 8000) * 2000;
        sm.setBonus(sm.getBonus() + a);
    }

    static void displaySalesManStats(SalesMan s) {
        System.out.println("SalesMan ID: " + s.getsId());
        System.out.println("SalesMan Name: " + s.getsName());
        System.out.println("Salary: " + s.getSalary());
        System.out.println("Bonus Earned: " + s.getBonus());
        System.out.println("Sales Done: " + s.getSalesDone());
        System.out.println();
    }

    static void simulateBonus(ArrayList<SalesMan> sm, int id, int salesDone) {
        for (SalesMan s : sm) {
            if (s.getsId() == id) {
                int res = s.getSalesDone() + salesDone;
                s.setSalesDone(res);
                addBonus(s, salesDone);
            }
        }
    }

}
