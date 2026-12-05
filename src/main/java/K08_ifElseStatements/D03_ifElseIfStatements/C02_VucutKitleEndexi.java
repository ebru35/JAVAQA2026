package K08_ifElseStatements.D03_ifElseIfStatements;

import java.util.Scanner;

public class C02_VucutKitleEndexi {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen kg olarak kilonuzu giriniz...");
        double kilo = scanner.nextDouble();

        System.out.println("Lutfen cm olarak boyunuzu giriniz...");
        int boy = scanner.nextInt();

        double vke = kilo*10000 / (boy *boy);



        System.out.println("Vucut kitle endeksiniz : " + vke);

        if (vke >30 ) System.out.println("obez");
        else if (vke>25) {
            System.out.println("kilolu");
        } else if (vke>20) {
            System.out.println("normal");
        }else {
            System.out.println("zayif");
        }


    }
}