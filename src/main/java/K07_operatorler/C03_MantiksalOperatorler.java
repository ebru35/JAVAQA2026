package K07_operatorler;

public class C03_MantiksalOperatorler {

    public static void main(String[] args) {



        char verilenHarf = 't';


        System.out.println( verilenHarf >= 'a'  && verilenHarf <='z'   ); // true


        System.out.println( verilenHarf >= 'a' && verilenHarf <='k' ); // false


        int verilenSayi = 25;


        System.out.println( verilenSayi >= 10 && verilenSayi <=99); // true



        System.out.println(verilenSayi >= 100 && verilenSayi <= 200); // false




        verilenHarf = 'y';



        System.out.println( verilenHarf <'a' || verilenHarf >'z'); // false




        System.out.println(verilenHarf<'a' || verilenHarf>'t'); // true




        verilenSayi = 25;


        System.out.println( verilenSayi <100 || verilenSayi>999); // true


        System.out.println( verilenSayi < 100 || verilenSayi > 200); // true




    }
}