import java.util.Scanner;
import java.lang.*;
public class uppercase
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    int count = 0; 
  
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
            
       if(ch >='A' && ch<= 'Z' ){
           count++ ; 
        
       


    }}
    System.out.println(count);
    }
}