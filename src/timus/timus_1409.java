package timus;

import java.util.Scanner;

public class timus_1409 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int garry = in.nextInt();
        int larry = in.nextInt();

        int garryNotShot = larry - 1;
        int larryNotShot = garry - 1;

        System.out.println(garryNotShot + " " + larryNotShot);

        in.close();
    }
}