import java.util.Scanner;
import java.lang.*;
public class removedupilicate
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    String result  = "";
    int count = 0; 
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
          
       if(result.indexOf(ch) == -1 ){
         result = result + ch;
         count++;
         
       }
       
       
    }

    
    System.out.println(result + " "+ count);
    }
}