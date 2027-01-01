public class Subarray {
    public static void Subarray(int nummbers[]){
        for(int i = 0; i<nummbers.length; i++){
            int start = i;
            for(int j = i; j<nummbers.length; j++){
                int end = j;
                for(int k = start; k<=end; k++){
                    System.out.print(nummbers[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int numbers[] = {1,2,3,4,5,6,7,89};
        Subarray(numbers);
    }
}
