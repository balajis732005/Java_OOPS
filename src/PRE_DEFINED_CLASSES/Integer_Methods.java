package PRE_DEFINED_CLASSES;

public class Integer_Methods {
    public static void main(String[] args) {
        int a=15;
        //int -> String
        String s = Integer.toString(a);
        System.out.println(s.getClass().getName()+" : "+s);
        //int to BinaryString
        System.out.println(Integer.toBinaryString(a));
        //int to OctalString
        System.out.println(Integer.toOctalString(a));
        //int to HexadecimalString
        System.out.println(Integer.toHexString(a));
        String str="1234";
        //String to Integer
        System.out.println(Integer.valueOf(str)); //-> Return Integer type
        //String to int
        System.out.println(Integer.parseInt(str)); //-> Return int type
    }
}
