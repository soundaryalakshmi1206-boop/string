
import java.util.Scanner;
import java.lang.*;
public class smallestoccurence
{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    int  mincount = a.length();
    char result = ' ';
    for(int i = 0 ; i< a.length() ; i++ )
         {  
            int count =0;
            for(int j = 0 ;j< a.length() ; j++){
       if(a.charAt(i) ==  a.charAt(j)){
          count++;
       }
      }
      if(count < mincount){
        mincount = count;
        result = a.charAt(i);
      }
    }
    System.out.println(mincount + " "+  result);
    }
}   
/* always takes the first ocuurence */















