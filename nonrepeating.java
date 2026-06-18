
import java.util.Scanner;
import java.lang.*;
public class nonrepeating 
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    String result = "";
    for(int i = 0 ; i< a.length() ; i++ )
         {  
            int count =0;
            for(int j = 0 ;j< a.length() ; j++){
       if(a.charAt(i) ==  a.charAt(j)){
          count++;
       }
       
      }
      if(count == 1){
         System.out.println(a.charAt(i));
         return;
      }
    }

    
    System.out.println("no non-repeating character");
    }
}   

