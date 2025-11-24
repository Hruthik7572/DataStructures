public class Super {
//    public void method(){
//        System.out.println("Super Class method");
//}

    public static void main(String[] args) {
        int n = 4;
        for(int r = 1; r<=n; r++) {
//            char a = 'a';
            for(int col = 1; col<=n; col++) {
                if(col >= r) {
                    System.out.print("* ");
//                    a++;
                }else {
                    System.out.print("");
                }
            }
            System.out.println();
        }
    }
}
