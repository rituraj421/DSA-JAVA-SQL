package PRACTICE.TCS.training;

import java.util.*;

public class customerGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customer = new ArrayList<>();
        boolean flag = true;
        while (flag) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            int amt = sc.nextInt();
            sc.nextLine();
            int points = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            if (s.equalsIgnoreCase("f")) {
                flag = false;
            }
            customer.add(new Customer(id, name, amt, points));
        }
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            rewardTracker.simulateReward(customer, customer.get(i).getcId(), arr[i]);
            rewardTracker.displayCustomerStats(customer.get(i));
        }
        sc.close();
    }
}

class Customer {
    long cId;
    String cName;
    int amtSpent;
    int points;

    Customer(long cId, String cName, int amtSpent, int points) {
        this.cId = cId;
        this.cName = cName;
        this.amtSpent = amtSpent;
        this.points = points;
    }

    // getters
    public int getAmtSpent() {
        return amtSpent;
    }

    public int getPoints() {
        return points;
    }

    public long getcId() {
        return cId;
    }

    public String getcName() {
        return cName;
    }

    // setters
    public void setAmtSpent(int amtSpent) {
        this.amtSpent = amtSpent;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setcId(long cId) {
        this.cId = cId;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }
}

class rewardTracker {
    static void addRewatd(Customer customer) {
        int a = customer.getAmtSpent() / 1000;
        customer.setPoints(a);
    }

    static void displayCustomerStats(Customer customer) {
        System.out.println("Customer Id : " + customer.getcId());
        System.out.println("name : " + customer.getcName());
        System.out.println("Amount Spent : " + customer.getAmtSpent());
        System.out.println("Points Earned : " + customer.getPoints());
        System.out.println();
    }

    static void simulateReward(ArrayList<Customer> customer, long id, int amtToAdd) {
        for (Customer c : customer) {
            if (c.getcId() == id) {
                int res = c.getAmtSpent() + amtToAdd;
                c.setAmtSpent(res);
                addRewatd(c);
            }
        }
    }
}