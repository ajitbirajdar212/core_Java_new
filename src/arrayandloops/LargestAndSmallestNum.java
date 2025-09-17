package arrayandloops;

public class LargestAndSmallestNum {
    public static void main(String[] args) {



    int[] array  = {1,4,5,4,6,11,77,8,9,10,44,78,77,44};
            int largest = array[0];
            int smallest = array[0];
            for (int i = 0;i < array.length; i++){
                if (array[i] > largest) {
                    largest = array[i];

                }
                if (array[i]< smallest)
                    smallest = array[i];
            }
        System.out.println("largest number of array " + largest);
        System.out.println("smallest number of array " + smallest);
    }
}
