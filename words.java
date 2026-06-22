import java.util.Scanner;
import java.lang.*;
public class words


{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine(); 
    String [] word = a.split(" ");  
    String so ="";
    int count = 0; 
  
    for(int i = 0 ; i< word.length ; i++ )
         {  so = so + word[i];
           count++ ; 

    }
    System.out.println(count );
    }
}