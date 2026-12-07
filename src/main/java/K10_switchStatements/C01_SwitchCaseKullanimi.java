package K10_switchStatements;

import java.util.Scanner;

public class C01_SwitchCaseKullanimi {

    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);
        System.out.println("haftanin kacinci gununu yazdirmak istersiniz ?");
        int gunNo = scanner.nextInt();


        switch (gunNo){

            case 1 : // gunNo == 1 oldugu durumda calisacak kodlar
                System.out.println("pazartesi");
                break;
            case 2 : // gunNo 2 oldugunda calisacak kodlar
                System.out.println("sali");
                break;
            case 3:
                System.out.println("carsamba");
                break;
            case 4 :
                System.out.println("persembe");
                break;
            case 5 :
                System.out.println("cuma");
                break;
            case 6 :
                System.out.println("cumartesi");
                break;
            case 7 :
                System.out.println("pazar");
                break;
            default:
                System.out.println("Girilen gun numarasi hatali");

        }

    }
}