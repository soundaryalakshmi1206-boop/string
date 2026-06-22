import java.util.Scanner;
import java.lang.*;
public class isalpha

{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    int count = 0;
    int account = 0; 
    
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
            
       if(Character.isAlphabetic(a.charAt(i))){
        
         count++;
       }

       else{

        account++;}
         }  System.out.println(" only alphabets" +" "+ count);
         System.out.println(" not only alphabets" +" "+ account);

  }

   }
    
    