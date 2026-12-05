package K08_ifElseStatements.D02_ifElseStatements;

import java.util.Scanner;

public class C05_Emeklilik {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen yasinizi giriniz...");
        double yas = scanner.nextDouble();


        if (yas >= 65) {
            System.out.println("Emekli olabilirsin...");
        } else {
            System.out.println( "Emekli olabilmek icin daha " +  (65-yas)  + " yil daha calismalisin."    );
        }
    }
}