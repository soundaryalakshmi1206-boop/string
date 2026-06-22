
import java.util.Scanner;
import java.lang.*;
public class isAlphanumeric

 
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine(); 
    
    for(int i = 0;i < a.length(); i++ ) {
        char ch = a.charAt(i);
     if(!Character.isLetterOrDigit(a.charAt(i))){
       System.out.println(" NOT ONLY alphanumeric");
       return;
      }
   }
   System.out.println("  ONLY alphanumeric");
  
  }}