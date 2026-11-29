import java.util.*;
public class Main {
    public static void main(String[] args) {
      String str="Irsh@d";
      String up="";
      for(int i=0;i<str.length();i++){
          if(str.charAt(i) >= 'a' && str.charAt(i) <= 'z'){
             up+=(char)(str.charAt(i)-32);
          }
          else{
            up+=str.charAt(i);
          }
      }
      System.out.println(up);
    }
}
