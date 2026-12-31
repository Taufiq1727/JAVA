public class rotated_hp_numbers {
    public static void rotated_numbers(int n){
        for(int i = 1 ; i <= n; i++){
            for(int j = 1; j<=n-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void FloydTriangle(int n, int counter){
        for(int i = 1; i<=n ; i++){
            for(int j = 1; j <=i; j++){
                System.out.print(counter + " ");
                counter++;
            }

            System.out.println();
        }
    }

    public static void Triange01(int n){
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=i; j++){
                if((i+j)%2 == 0){
                    System.out.print("1");
                }else{
                    System.out.print(0);
                }
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        // rotated_numbers(7);
        // FloydTriangle(5,0);
        Triange01(8);
    }
}
