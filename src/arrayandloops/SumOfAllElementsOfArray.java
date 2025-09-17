package arrayandloops;

public class SumOfAllElementsOfArray {
    public static void main(String[] args) {
        int [] array ={5,7,8,10,2,1,3,4,6,9};
        int num = 0;
        for(int i = 0;i<array.length;i++){
            num = num+array[i];
        }
        System.out.println("sum of elements of " +num);

    }
}
