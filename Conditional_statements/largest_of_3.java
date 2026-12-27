public class largest_of_3 {
    public static void main(String[] args) {
        int a = 4;
        int b = 5;
        int c = 8;

        if(a > b && a > c){
            System.out.println("a is largest");
        }else if(b > a && b > c ){
            System.out.println("b is largest");
        }else{
            System.out.println("c is largest");
        }
    }
}
