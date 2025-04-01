package PRACTICE.TCS.training;

import java.util.*;

class Player {
    long pId;
    String pName;
    int levels;
    int badges;

    Player(long pId, String pName, int levels, int badges) {
        this.pId = pId;
        this.pName = pName;
        this.levels = levels;
        this.badges = badges;
    }

    // getters
    public int getBadges() {
        return badges;
    }

    public int getLevels() {
        return levels;
    }

    public long getpId() {
        return pId;
    }

    public String getpName() {
        return pName;
    }

    // setters
    public void setBadges(int badges) {
        this.badges = badges;
    }

    public void setLevels(int levels) {
        this.levels = levels;
    }

    public void setpId(long pId) {
        this.pId = pId;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

}

class achievementTracker {
    static void completelevel(Player player) {
        int a = player.getLevels() / 3;
        player.setBadges(a);
    }

    static void displayPlayrStat(Player player) {
        System.out.println("Player Id : " + player.getpId());
        System.out.println("Name : " + player.getpName());
        System.out.println("Levels Completed : " + player.getLevels());
        System.out.println("Badges Earned : " + player.getBadges());
        System.out.println();
    }

    static void simulateGamePlay(ArrayList<Player> player, long id, int levelsToIpdate) {
        for (Player p : player) {
            if (p.getpId() == id) {
                int a = p.getLevels() + levelsToIpdate;
                p.setLevels(a);
                completelevel(p);
            }
        }
    }
}

public class gameTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Player> player = new ArrayList<>();
        boolean flag = true;
        while (flag) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            int levels = sc.nextInt();
            sc.nextLine();
            int badges = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            if (s.equalsIgnoreCase("f")) {
                flag = false;
            }
            player.add(new Player(id, name, levels, badges));
        }
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            achievementTracker.simulateGamePlay(player, player.get(i).getpId(), arr[i]);
            achievementTracker.displayPlayrStat(player.get(i));
        }
        sc.close();
    }
}