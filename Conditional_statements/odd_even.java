import java.util.*;
public class odd_even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if( a % 2 == 0 ){
            System.out.println(String.format("%d is Even", a));
        }else{
            System.out.println(String.format("%d is Odd",a));
        }
    }
}
