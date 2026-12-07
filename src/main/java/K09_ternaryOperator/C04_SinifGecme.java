package K09_ternaryOperator;

import java.util.Scanner;

public class C04_SinifGecme {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen notunuzu giriniz...");
        double not = scanner.nextDouble();


        System.out.println( not>=50 ?  "Sinifi gectin"  : "Maalesef kaldin"  );


    }
}