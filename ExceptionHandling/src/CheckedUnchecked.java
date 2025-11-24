import java.io.*;
public class CheckedUnchecked {
    static  void  fun1()throws FileNotFoundException{
        FileInputStream fi = new FileInputStream("My.txt");
//        try{
//            System.out.println(10/0);
//        }catch (Exception e){
//            System.out.println("Divisor cannot be Zero,Try Again!!");
//            System.out.println(e.getMessage());
//            System.out.println(e.getCause());
//        }

    }
    static void fun2(){
        try {
            fun1();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    static  void  fun3(){
        fun2();
    }

    public static void main(String[] args) {
        fun3();
    }
}
