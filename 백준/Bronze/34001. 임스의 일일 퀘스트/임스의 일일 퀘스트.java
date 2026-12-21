import java.util.*;

public class Main {
    static class Quest {
        int level, r1, r2;
        Quest(int level, int r1, int r2) {
            this.level = level;
            this.r1 = r1;
            this.r2 = r2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt();

        Quest[] arcane = {
            new Quest(200, 210, 220),
            new Quest(210, 220, 225),
            new Quest(220, 225, 230),
            new Quest(225, 230, 235),
            new Quest(230, 235, 245),
            new Quest(235, 245, 250)
        };

        Quest[] grandis = {
            new Quest(260, 265, 270),
            new Quest(265, 270, 275),
            new Quest(270, 275, 280),
            new Quest(275, 280, 285),
            new Quest(280, 285, 290),
            new Quest(285, 290, 295),
            new Quest(290, 295, 300)
        };

        printMonsters(L, arcane);
        printMonsters(L, grandis);
    }

    private static void printMonsters(int L, Quest[] regions) {
        StringBuilder sb = new StringBuilder();
        for (Quest q : regions) {
            if (L < q.level) sb.append("0 ");
            else if (L >= q.r2) sb.append("100 ");
            else if (L >= q.r1) sb.append("300 ");
            else sb.append("500 ");
        }
        System.out.println(sb.toString().trim());
    }
}