import java.util.*;

public class LargetsOfThreeNumbers{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();

        if(number1 > number2){
             if(number1 > number3){
                System.out.println("number "+ number1 + "is a largest");
             }else{
                System.out.println("number "+ number3 + "is a largest");
             }

        }else if(number2 > number1){
             if(number2 > number3){
                System.out.println("number "+ number2 + "is a largest");
             }else{
                System.out.println("number "+ number3 + "is a largest");
             }
        }else{
            if(number3 > number2){
                System.out.println("number "+ number3 + "is a largest");
             }else{
                System.out.println("number "+ number2 + "is a largest");
             }
        }
       
    }
}