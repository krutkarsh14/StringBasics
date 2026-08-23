public class NoOfvowels {
    public static void main(String[] args) {
        String str = "utkarsh kumar";
        //  yese loop chala ke string print karaya jata hai
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count ++;

            }

        }
        System.out.print(count);
    }
}
