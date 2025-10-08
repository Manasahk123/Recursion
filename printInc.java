import java.util.*;
public class printInc {
    public static void printdec(int n){
    if(n==1){
        System.out.println(n);
        return;
    }
    printdec(n-1);
    System.out.println(n+" ");

}
    public static void main(String args[]){
printdec(5);
    }
}
