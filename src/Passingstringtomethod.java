public class Passingstringtomethod {
    public static void change(int x){
        x = 23;
    }

    public static void main(String[] args) {
        int x = 10;
        change(x);
        System.out.println(x);
    }
}