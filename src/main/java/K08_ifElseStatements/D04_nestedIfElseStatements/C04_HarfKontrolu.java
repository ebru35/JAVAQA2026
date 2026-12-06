package K08_ifElseStatements.D04_nestedIfElseStatements;

import java.util.Scanner;

public class C04_HarfKontrolu {
    public static void main(String[] args) {




        Scanner scanner = new Scanner(System.in);
        System.out.println("Bir karakter giriniz..");
        char karakter= scanner.next().charAt(0);

        if ('a'<=karakter && karakter<='z'){

            if (karakter == 'a') System.out.println("guzel harf");
            else if (karakter=='b' || karakter=='c' || karakter=='d') System.out.println("idare eder");
            else System.out.println("girilen kucuk harfi begenmedim");


        } else if (Character.isUpperCase(karakter)) {

            if (karakter == 'K') System.out.println("guzel harf");
            else if (karakter=='L' || karakter=='V' || karakter=='Z') System.out.println("idare eder");
            else System.out.println("girilen buyuk harfi begenmedim");

        } else {

            System.out.println("Tanimlanmamis karakter");
        }


    }
}