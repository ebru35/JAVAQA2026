package K08_ifElseStatements.D04_nestedIfElseStatements;

import java.util.Scanner;

public class C02_Indirim1 {

    public static void main(String[] args) {




        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen urun adedi giriniz...");
        int urunAdedi = scanner.nextInt();

        System.out.println("Urunun indirimsiz fiyatini girin...");
        double urunFiyati = scanner.nextDouble();

        double indirimsizToplamFiyat = urunFiyati*urunAdedi;

        System.out.println("Musteri kartiniz var mi ? E: Evet H: Hayir");
        char kartVarMi = scanner.next().toUpperCase().charAt(0);



        if (kartVarMi == 'E'){

            if (urunAdedi<0){
                System.out.println("Urun adedi negatif olamaz");
            } else if (urunAdedi >= 10) {
                System.out.println("%20 indirimli toplam fiyat : " + indirimsizToplamFiyat*80/100);
            }else {
                System.out.println("%15 indirimli toplam fiyat : " + indirimsizToplamFiyat*85/100);
            }

        } else if (kartVarMi == 'H') {

            if (urunAdedi<0){
                System.out.println("Urun adedi negatif olamaz");
            } else if (urunAdedi >= 10) {
                System.out.println("%15 indirimli toplam fiyat : " + indirimsizToplamFiyat*85/100);
            }else {
                System.out.println("%10 indirimli toplam fiyat : " + indirimsizToplamFiyat*90/100);
            }

        } else {
            System.out.println("kart var mi icin E veya H girmelisiniz");
        }

    }
}