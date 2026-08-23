import java.util.Scanner;

public class IntToString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        String s = " ";
//        s += n ;
//        System.out.println(s); // we can change integer to string like this
//          String s = Integer.toString(n);
//          System.out.println(s);
          // how to convert string to integer;
          String str = "3454333";
          int n = Integer.parseInt(str);
        System.out.println(n);

    }
}
