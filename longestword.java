
    
import java.util.Scanner;
import java.lang.*;
public class longestword {

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine();  
    String[] result  = a.split( " ");
    String longest = "";
    for(int i = 0 ; i< result.length; i++ ){
        if(result[i].length() > longest.length()){
            longest = result[i];
        }
        

    }
         
         
       
     System.out.println(longest); 
     
    

    
   
}   


}
