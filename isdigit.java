import java.util.Scanner;
import java.lang.*;
public class isdigit

{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    int count = 0; 
    
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
            
       if(Character.isDigit(ch)){
        
         count++;
       }

       else{

        System.out.println(" not only digiths" );}
         }  System.out.print(" only digiths" +" "+ count);

  }

   }
    
    