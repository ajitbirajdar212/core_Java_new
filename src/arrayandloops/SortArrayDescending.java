package arrayandloops;

public class SortArrayDescending {
    public static void main(String[] args) {
        int [] array = {5,8,9,10,6,7,3,2,4,1};

        for(int i =0; i<array.length; i++){

            for(int j =0; j<array.length; j++){
                if(array[i]> array[j]){
                    int temp = array[i];
                    array[i] = array[j];
                    array[j]= temp;
                }
            }
        }
        for(int i =0; i<array.length;i++){
            System.out.println("Elements in array " +array[i]);
        }

    }
}
