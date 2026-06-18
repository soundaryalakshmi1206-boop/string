import java.util.Scanner;
import java.lang.*;
public class special
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    int count = 0; 
    a = a.toUpperCase();
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
            
       if(ch >= 'A' && ch<= 'Z' || ch >= '0' && ch<= '9'){
          break;
       }
       else{
        count++;
       }
       
    }

    
    System.out.println(count);
    }
}