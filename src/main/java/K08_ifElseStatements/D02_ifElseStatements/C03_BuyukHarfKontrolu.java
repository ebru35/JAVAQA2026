package K08_ifElseStatements.D02_ifElseStatements;

import java.util.Scanner;

public class C03_BuyukHarfKontrolu {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen bir karakter giriniz...");
        char karakter = scanner.next().charAt(0);



        if (karakter >= 'A' && karakter <='Z'){
            System.out.println("Girilen karakter buyuk harf");
        }else System.out.println("Girilen karakter buyuk harf degil ");



        if (Character.isUpperCase(karakter)){
            System.out.println("Girilen karakter buyuk harf");
        } else System.out.println("Girilen karakter buyuk harf degil ");

    }
}