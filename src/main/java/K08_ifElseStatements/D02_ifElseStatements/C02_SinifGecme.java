package K08_ifElseStatements.D02_ifElseStatements;

import java.util.Scanner;

public class C02_SinifGecme {

    public static void main(String[] args) {


        Scanner scanner =new Scanner(System.in);
        System.out.println("Lutfen notunuzu giriniz...");
        double not=scanner.nextDouble();

        if (not >= 50){
            System.out.println("Sinifi gectin...");
        }else {
            System.out.println("maalesef kaldin...");
        }


    }
}