public class BuiltInMethods {
    public static void main(String[] args) {
        String s = "Utkarsh Kumar";
        System.out.println(s.indexOf('k'));
        System.out.println(s.indexOf('y')); // if it is not present in the string then it show -1 index;
        System.out.println(s.toLowerCase()); // its make all string in lowercase
        System.out.println(s.toUpperCase()); // its make all the character or the string in uppercase
        System.out.println(s.contains("karsh")); // this is checks the substring of string
        System.out.println(s.startsWith("Utk")); // true kya isse start ho raha hai
        System.out.println(s.endsWith("umar")); // give true

    }
}
