import java.util.*;
public class OctalConversion {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter Value to covert-> ");
        int num=s.nextInt();
        System.out.println("Octal Value is = "+octalConversion(num));   
    }
    public static String octalConversion(int n){
        String res="";
        if(n<=0){
            return "Invalid Enter positive Value";
        }
        while(n>0){
            int rem=n%8;
            res=rem+res;
            n=n/8;
        }

       return res;
    }
}
