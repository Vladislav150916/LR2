package timus;

import java.util.Scanner;

public class timus_1567 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String sms = in.nextLine();
        int cost = 0;

        for (int i = 0; i < sms.length(); i++ ){
            char symbol = sms.charAt(i);
            switch (symbol){
                case 'a':
                case 'd':
                case 'g':
                case 'j':
                case 'm':
                case 'p':
                case 's':
                case 'v':
                case 'y':
                case '.':
                case ' ':
                    cost += 1;
                    break;
                case 'b':
                case 'e':
                case 'h':
                case 'k':
                case 'n':
                case 'q':
                case 't':
                case 'w':
                case 'z':
                case ',':
                    cost += 2;
                    break;
                default:
                    cost += 3;

            }
        }
        System.out.println(cost);
        in.close();
    }
}