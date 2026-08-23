public class SubStringInString {
    public static void main(String[] args) {
        String s = "satyaprakash";
//        System.out.println(s.substring(5)); // index 5 ke bad all print kar dega
//        System.out.println(s.substring(1,5)); // ye atya print kar dega
        for (int i = 0; i < s.length(); i++) {
            for(int j = i+1; j <= s.length(); j++) {
                System.out.println(s.substring(i,j));
            }
        }
    }
}
