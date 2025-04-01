package PRACTICE.TCS.training;

import java.util.*;
class Salesman {
    int sid;
    String sname;
    int sal;
    int bon;
    int salesd;

    Salesman(int sid, String sname, int sal, int bon, int salesd) {
        this.sid = sid;
        this.sname = sname;
        this.sal = sal;
        this.bon = bon;
        this.salesd = salesd;

    }

    public int getsid() {
        return sid;
    }

    public String getsname() {
        return sname;
    }

    public int getsal() {
        return sal;
    }

    public int getbon() {
        return bon;
    }

    public int getsalesd() {
        return salesd;
    }

    public void setsid(int sid) {
        this.sid = sid;
    }

    public void setsname(String sname) {
        this.sname = sname;
    }

    public void setsal(int sal) {
        this.sal = sal;
    }

    public void setbon(int bon) {
        this.bon = bon;
    }

    public void setsalesd(int salesd) {
        this.salesd = salesd;
    }
}

class Bonus {
    static void addbonus(Salesman arr, int salesdone) {
        int a = (salesdone / 8000) * 2000;
        arr.setbon(arr.getbon() + a);
    }

    static void display(Salesman arr) {
        System.out.println("SalesMan ID : " + arr.getsid());
        System.out.println("SalesMan Name: " + arr.getsname());
        System.out.println("Salary: " + arr.getsal());
        System.out.println("Bonus Earned: " + arr.getbon());
        System.out.println("Sales Done: " + arr.getsalesd());
        System.out.println();
    }

    static void simulate(ArrayList<Salesman> List, int ID, int SalesDone) {
        for (Salesman i : List) {
            if (i.getsid() == ID) {
                int x = i.getsalesd() + SalesDone;
                i.setsalesd(x);
                addbonus(i, SalesDone);

            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SalesMan> List1 = new ArrayList<>();
        boolean flag = true;
        while (flag) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            int salary = sc.nextInt();
            int bonus = sc.nextInt();
            int salesdone = sc.nextInt();
            sc.nextLine();
            String c = sc.nextLine();
            if (c.equalsIgnoreCase("n")) {
                flag = false;
            }
            List1.add(new SalesMan(id, name, salary, bonus, salesdone));
            // List1.add(new Salesman(id, name, salary, bonus, salesdone));
        }

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            // Bonus.simulate(List1, List1.get(i).getsId(), arr[i]);
            // Bonus.display(List1.get(i));
        }
    }
}
