package K08_ifElseStatements.D03_ifElseIfStatements;

import java.util.Scanner;

public class C06_CokluDegisken_IndirimHesaplama {

    public static void main(String[] args) {




        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen urun adedi giriniz...");
        int urunAdedi = scanner.nextInt();

        System.out.println("Urunun indirimsiz fiyatini girin...");
        double urunFiyati = scanner.nextDouble();

        double indirimsizToplamFiyat = urunFiyati*urunAdedi;

        System.out.println("Musteri kartiniz var mi ? E: Evet H: Hayir");
        char kartVarMi = scanner.next().toUpperCase().charAt(0);


        if (kartVarMi=='E' && urunAdedi>10){
            System.out.println("%20 indirimli toplam fiyat : " + indirimsizToplamFiyat*80/100);
        } else if (kartVarMi=='E' ) { // && urunAdedi<=10
            System.out.println("%15 indirimli toplam fiyat : " + indirimsizToplamFiyat*85/100);
        } else if (kartVarMi=='H' && urunAdedi>10) {
            System.out.println("%15 indirimli toplam fiyat : " + indirimsizToplamFiyat*85/100);
        } else if (kartVarMi=='H' && urunAdedi<=10) {
            System.out.println("%10 indirimli toplam fiyat : " + indirimsizToplamFiyat*90/100);
        }


    }
}