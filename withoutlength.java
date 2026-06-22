

import java.util.Scanner;
import java.lang.*;
public class withoutlength 
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    int len = 0;
    for(char ch :a.toCharArray())
         {  len++;}
          
    

    
    System.out.print(len);
    }
}   


