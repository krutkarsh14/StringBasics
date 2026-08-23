public class StringEqualComparison {
    public static void main(String[] args) {
        String s1 = "karsh";
        String s2 =  new String("karsh");
        System.out.println(s1 == s2); // ye false dega
        System.out.println(s1.equals(s2)); // ye charcter by charcter compare hoga and true dega

          String s3 = "karsh";
          String s4 = "karsh";
        System.out.println(s3 == s4); // ye true dega becouse string compare hoga


    }
}
