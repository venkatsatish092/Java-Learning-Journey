import java.util.*;
public class BinaryConv {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter Value to covert-> ");
        int num=s.nextInt();
        System.out.println("Binary Value is = "+BinaryConversion(num));   
    }
    public static String BinaryConversion(int n){
        String res="";
        if(n<=0){
            return "Invalid Enter positive Value";
        }
        while(n>0){
            int rem=n%2;
            res=rem+res;
            n=n/2;
        }

       return res;
    }
}
