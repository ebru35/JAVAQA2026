package K09_ternaryOperator;

import java.util.Scanner;

public class C07_NestedTernary {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Lutfen bir tamsayi giriniz...");
        int sayi = scanner.nextInt();

        System.out.println( sayi > 0 ?  "pozitif" : sayi<0 ? "negatif" : "notr"   );


        System.out.println(

                sayi%2 == 0

                        ?

                        sayi % 5 == 0 ? "5'in kati" : "5'in kati degil" // sayi cift oldugunda calisacak kodlar

                        :

                        sayi % 3 == 0 ? "3'un kati" : "3'un kati degil"    //"tek oldugunda calisacak kodlar"

        );


    }
}