import java.util.Scanner;
import java.lang.*;
public class pailndrome{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    char [] ch = s.toCharArray();
   String rev = "";
    for(int i = s.length()-1 ; i>=0 ; i-- ){
        rev = rev +  s.charAt(i);
    }
    if(s.equals(rev)){
        System.out.println("pailndrome");
    }
    else{
        System.out.println(" Not a pailndrome");
    }
    }
}