package K07_operatorler;

public class C01_EsitligiKontrolEtme {

    public static void main(String[] args) {

        int a = 5;
        int b = 8;
        int c = 3;

        System.out.println(   a == b );
        System.out.println( b == a+c );

        System.out.println( b > c );

        System.out.println( c > a );

        System.out.println( a = b);

        System.out.println( c = a-b );

        System.out.println( a != c);

        System.out.println( a != b );

        System.out.println( a >= b );




        System.out.println(   'a'  <= 'c');

        System.out.println( 'a' == 'a');

        System.out.println( 'b' != 'b');

        System.out.println( 'd' != 'e');





        String s1 = "Ali";
        String s2 = "Ali";
        String s3 = "A" + "l" + "i";
        String s4 = "A";
        String s5 = "li";
        String s6 = s4+s5;
        String s7 = new String("Ali");

        System.out.println( s1 == s2 );
        System.out.println( s1 == s3 );
        System.out.println( s1 == s6 );
        System.out.println( s1 == s7 );



        System.out.println( s1.equals(s2) );
        System.out.println( s1.equals(s3) );
        System.out.println( s1.equals(s6) );
        System.out.println( s1.equals(s7) );

        System.out.println(s1.equals("ali"));
        System.out.println(s1.equals("ALI"));
        System.out.println(s1.equals("Ali "));


    }
}