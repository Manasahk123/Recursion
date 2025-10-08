import java.util.*;
public class sumofnatural {
    public static int natural(int n){
         if(n==1){
            return n;
         }
        
         int sum=n+natural(n-1);
         return sum;
    }
    public static void main(String[] args) {
        System.out.println( natural(4));
    }
}
