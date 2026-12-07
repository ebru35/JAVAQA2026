package K10_switchStatements;

import java.util.Scanner;

public class C02_HaftaIciHaftaSonu {

    public static void main(String[] args) {




        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen gun ismini giriniz...");
        String gunIsmi = scanner.nextLine().toLowerCase();

        // Pazar  , PAZAR, pazar, PAzar, PaZaR ==> pazar

        switch ( gunIsmi ){

            case "pazartesi" :
            case "sali" :
            case "carsamba" :
            case "persembe" :
            case "cuma" :
                System.out.println("haftaici");
                break;
            case "cumartesi" :
            case "pazar" :
                System.out.println("haftasonu");
                break;
            default:
                System.out.println("Girilen gun ismi yanlis...");
        }


        boolean emekliMi = true;
        long sayiLong = 45;
        float sayiFloat = 46.8F;
        double sayiDouble = 57;
        char chr = 'y';
        short sayiShort = 90;


        switch (chr){

        }

    }
}