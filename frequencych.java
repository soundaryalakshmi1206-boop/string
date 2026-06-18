import java.util.Scanner;
import java.lang.*;
public class frequencych
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    char d = sc.next().charAt(0);
    int count = 0; 
    for(int i = 0 ; i< a.length() ; i++ )
         {  char ch = a.charAt(i);
            
       if(ch == d){
          count++;
       }
       
       
    }

    
    System.out.println(count);
    }
}