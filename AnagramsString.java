public class Main {
    public static void main(String[] args) {

        String str1 = "race";
        String str2 = "care";
        if (str1.length() == str2.length()) {
            boolean isAnagram = true;
            for (int i = 0; i < str1.length(); i++) {
                char ch = str1.charAt(i);
                int index = str2.indexOf(ch);
                if (index != -1) {
                    str2 = str2.substring(0, index) 
                         + str2.substring(index + 1);
                }
                else {
                    isAnagram = false;
                    break;
                }
            }
            if (isAnagram) {
                System.out.println("Anagram");
            } else {
                System.out.println("Not Anagram");
            }
        }
        else {
            System.out.println("Not Anagram");
        }
    }
}
