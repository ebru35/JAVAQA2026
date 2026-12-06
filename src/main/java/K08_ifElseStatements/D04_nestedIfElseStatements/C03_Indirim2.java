package K08_ifElseStatements.D04_nestedIfElseStatements;

import java.util.Scanner;

public class C03_Indirim2 {
    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen urun adedi giriniz...");
        int urunAdedi = scanner.nextInt();

        System.out.println("Urunun indirimsiz fiyatini girin...");
        double urunFiyati = scanner.nextDouble();

        double indirimsizToplamFiyat = urunFiyati*urunAdedi;

        System.out.println("Musteri kartiniz var mi ? E: Evet H: Hayir");
        char kartVarMi = scanner.next().toUpperCase().charAt(0);


        if (urunAdedi<0){
            System.out.println("Urun adedi sifirdan kucuk olamaz");

        } else if (urunAdedi>=10) {

            if (kartVarMi == 'E'){
                System.out.println("%20 indirimli toplam fiyat : " + indirimsizToplamFiyat*80/100);
            } else if (kartVarMi == 'H') {
                System.out.println("%15 indirimli toplam fiyat : " + indirimsizToplamFiyat*85/100);
            }else{
                System.out.println("kart var mi icin E veya H girmelisiniz");
            }


        } else {

            if (kartVarMi == 'E'){
                System.out.println("%15 indirimli toplam fiyat : " + indirimsizToplamFiyat*85/100);
            } else if (kartVarMi == 'H') {
                System.out.println("%10 indirimli toplam fiyat : " + indirimsizToplamFiyat*90/100);
            }else{
                System.out.println("kart var mi icin E veya H girmelisiniz");
            }

        }

    }
}