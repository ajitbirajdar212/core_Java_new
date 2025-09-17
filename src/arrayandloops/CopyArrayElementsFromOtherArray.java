package arrayandloops;

public class CopyArrayElementsFromOtherArray {
    public static void main(String[] args) {
        int[] array = {2,5,7,8,9,6,4,3,1,10};
        int[] dummy = new int[array.length] ;
        for(int i =0;i< array.length;i++){
            dummy[i] = array[i];

        }
        for(int j =0;j <dummy.length;j++){
            System.out.println("elements are array copied " + dummy [j]);
        }
    }
}
