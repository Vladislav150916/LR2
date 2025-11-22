package timus;

import java.util.ArrayList;
import java.util.Scanner;

public class timus_1001 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        ArrayList<Long> array = new ArrayList<>();

        while (in.hasNextLong()){
            array.add(in.nextLong());
        }

        for (int i = (array.size() - 1); i >= 0; i--){
            System.out.printf("%.4f%n", Math.sqrt(array.get(i)));
        }

        in.close();
    }
}