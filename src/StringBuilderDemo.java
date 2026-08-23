public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder("utkarsh");
        System.out.println(s);
        s.append(" kumar");
        System.out.println(s);
        System.out.println(s.length() + " " + s.capacity());
    }
}