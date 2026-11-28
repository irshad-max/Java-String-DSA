import java.util.*;
public class Main {
    public static void main(String[] args) {
      String str="irshad";
      String up="";
      for(int i=0;i<str.length();i++){
         up+=(char)(str.charAt(i)-32);
      }
      System.out.println(up);
    }
}
