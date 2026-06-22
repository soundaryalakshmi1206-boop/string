
    
import java.util.Scanner;
import java.lang.*;
public class shortestword {

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    String[] word = a.split( " ");
    String shortest = word[0];
    for(int i = 0 ; i< word.length; i++ ){
        if(word[i].length() < shortest.length()){
            shortest = word[i] ;
        }
        

    }
         
         
       
     System.out.println(shortest); 
     
    

    
   
}   


}
