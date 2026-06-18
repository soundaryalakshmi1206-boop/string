

import java.util.Scanner;
import java.lang.*;
public class reversesentence 
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    String rev = "";
    for(int i = a.length()-1 ; i >= 0 ; i--)
         {  
            char ch = a.charAt(i);
            rev =  rev + ch ;
            if(rev == " "){
                System.out.print(" ");
            }
    }
    

    
    System.out.print(rev);
    }
}   


