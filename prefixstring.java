
import java.lang.*;
public class prefixstring
{
    public static void main(String[] args){

String s1 = "abcd";
String s2 = "abef";

String result = "";

for (int i = 0; i < Math.min(s1.length(), s2.length()); i++) {
    if (s1.charAt(i) == s2.charAt(i)) {
        result += s1.charAt(i);
    } else {
        break;
    }
}

System.out.println(result);
    }
}