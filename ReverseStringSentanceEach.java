import java.util.*;
public class Main {
    public static void main(String[] args) {
      String str="hello world java";
      String reverse="";
      int k=0;
      for(int i=0;i<str.length();i++){
        if(str.charAt(i)==' ' || i==str.length()-1){
          for(int j=i;j>=k;j--){
            reverse+=str.charAt(j);
          }
          k=i;
        }
      }
      System.out.println(reverse);
    }
}
