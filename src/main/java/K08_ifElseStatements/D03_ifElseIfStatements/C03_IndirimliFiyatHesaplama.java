package K08_ifElseStatements.D03_ifElseIfStatements;

import java.util.Scanner;

public class C03_IndirimliFiyatHesaplama {

    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen kac urun aldiginizi giriniz...");
        int adet = scanner.nextInt();

        System.out.println("Lutfen bir urun fiyatini giriniz...");
        double urunFiyati = scanner.nextDouble();

        double toplamIndirimsizFiyat = adet * urunFiyati;

        if (  adet<=0 || urunFiyati <=0 ) {
            System.out.println("Urun adedi ve fiyat olarak pozitif degerler girilmeli");
        } else if ( adet >=100 ) {
            System.out.println("Indirimli toplam fiyat : " + toplamIndirimsizFiyat * 75 / 100 );
        } else if (adet >= 50) {
            System.out.println("Indirimli toplam fiyat : " + toplamIndirimsizFiyat * 80 / 100 );

        } else if (adet >=10) {
            System.out.println("Indirimli toplam fiyat : " + toplamIndirimsizFiyat * 90 / 100 );

        } else {
            System.out.println("Maalesef indirim hakkiniz yok, toplam fiyat : " + toplamIndirimsizFiyat);
        }


    }
}