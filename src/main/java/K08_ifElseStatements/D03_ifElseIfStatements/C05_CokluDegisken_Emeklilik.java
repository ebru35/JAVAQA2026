package K08_ifElseStatements.D03_ifElseIfStatements;

import java.util.Scanner;

public class C05_CokluDegisken_Emeklilik {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        System.out.println("Lutfen cinsiyetinizi giriniz. E: erkek, K:kadin");
        char cinsiyet = scanner.next().toUpperCase().charAt(0);



        System.out.println("Lutfen yasinizi giriniz...");
        double yas = scanner.nextDouble();

        if ( yas<15 || yas>80 ||    !(cinsiyet == 'E' || cinsiyet =='K')  ){
            System.out.println("Girilen degerleri gozden gecirin");
        } else if ( cinsiyet == 'K' && yas >=60) {
            System.out.println("Kadin emekli olabilir");
        } else if (cinsiyet == 'K' && yas<60) {
            System.out.println("Emekli olmak icin " + (60-yas) + " yil daha calismalisin");
        } else if (cinsiyet=='E' && yas >=65 ) {
            System.out.println("Erkek emekli olabilir...");
        } else if (cinsiyet =='E' && yas<65) {
            System.out.println("Emekli olmak icin " + (65-yas) + " yil daha calismalisin");
        }


    }
}