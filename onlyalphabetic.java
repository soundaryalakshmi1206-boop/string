
import java.util.Scanner;
import java.lang.*;
public class onlyalphabetic
 
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine(); 
    
    for(int i = 0;i < a.length();i++) {
      char ch = a.charAt(i);
     if(!Character.isLetter(a.charAt(i)));{
       System.out.println(" NOT ONLY alphabets");
       return;
      }
   }
   System.out.println("  ONLY alphabets");
  
  }}
  /*if (!((ch >= 'a' && ch <= 'z') ||
      (ch >= 'A' && ch <= 'Z')))
{
    System.out.println("Not Only Alphabets");
    return;
} */