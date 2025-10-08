import java.util.*;
public class remove{

    public static void removeDuplicate( String str, StringBuilder sb,boolean map[],int i){
      if(i==str.length()){
        System.out.println(sb);
        return;
      }

      char currChar=str.charAt(i);
      if(map[currChar-'a']==true){
        removeDuplicate(str,sb,map,i+1);
      }else{
        map[currChar-'a']=true;
        removeDuplicate(str,sb.append(currChar),map,i+1);
      }
    }
    public static void main(String args[]) {
       String str="mmaannasasa";
     removeDuplicate(str,new StringBuilder(""),new boolean[26],0);
    }
}
