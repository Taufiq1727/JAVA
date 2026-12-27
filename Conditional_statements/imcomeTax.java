import java.util.*;
public class imcomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();

        if(income < 500000){
            System.out.println("0% tax you get the full amount");
        }else if(income >= 500000 && income <= 1000000 ){
            System.out.println("20% tax");
            System.out.println("Your tax amount is " + income*0.2);



        }
        else{
            System.out.println("30% tax");
            System.out.println("Your tax amount is" + income*0.3);
        }
        
    }
}
