import java.util.Scanner;
import java.lang.*;
public class replace{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();   
     a = a.toLowerCase();
   
   String rep = ""; 
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
            
        if(ch == 'a'|| ch == 'e' || ch == 'i' || ch == 'o'|| ch == 'u'){
           rep += '*';
        }
        else{
            rep += ch;
        }
    }
 System.out.print(rep);
    
   
    }
}