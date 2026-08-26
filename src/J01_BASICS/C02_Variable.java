package J01_BASICS;

public class C02_Variable {
    public static void main(String[] args){
        //INTEGERS --->byte,short,int,long
        //Binary(2), Octal(8) ,Hexadecimal(16) number system
        //byte b =5;in int
        //byte b =0b101; in binary
        //byte b =05; 0-7 octal
        //byte b =0X5; in hexadecimal
        //byte b =5; in decimal
        byte b = 5;
        short s = 10;
        int i = 2000;
        long l =12_34_56_789;
        // if u waana write too long number in long like 123456789 so use underscore so it can be readable

        //real number
        float f = 10.56f;// single precision
        //double d =23.6358; // double precision ---> standard way
        double d = 6.022e23; // 6.022 * 10^23

        //charcters
        char c = 'a'; // 'a' --> integer --> binary --> store

        //boolean
        boolean bool = false;

        System.out.println("integer value-->"+b+','+s+','+i+','+l);
        System.out.println("floating value --->"+f+","+d);
        System.out.println("character values --->"+c);
        System.out.println("boolean values --->"+bool);
    }
}
