package K08_ifElseStatements.D04_nestedIfElseStatements;

import java.util.Scanner;

public class C01_EmeklilikHesabi {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        System.out.println("Lutfen cinsiyetinizi giriniz. E: erkek, K:kadin");
        char cinsiyet = scanner.next().toUpperCase().charAt(0);

        System.out.println("Lutfen yasinizi giriniz...");
        double yas = scanner.nextDouble();


        if (cinsiyet == 'K'){

            if (yas<15 || yas>80){
                System.out.println("Girilen yas icin emeklilik kontrol edilemez");
            } else if (yas>=60) {
                System.out.println("Kadin, 60 yasindan buyuk. Emekli olabilir");
            } else {
                System.out.println("Emekli olmak icin " + (60-yas) + " yil daha calismalisin");
            }


        } else if (cinsiyet == 'E') {

            if (yas<15 || yas>80){
                System.out.println("Girilen yas icin emeklilik kontrol edilemez");
            } else if (yas>=65) {
                System.out.println("Erkek, 65 yasindan buyuk. Emekli olabilir");
            } else {
                System.out.println("Emekli olmak icin " + (65-yas) + " yil daha calismalisin");
            }

        } else System.out.println("Cinsiyet olarak E veya K secmelisiniz");

    }
}