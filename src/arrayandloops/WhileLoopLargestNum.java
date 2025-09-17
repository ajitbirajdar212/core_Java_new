package arrayandloops;

public class WhileLoopLargestNum {
    public static void main(String[] args) {
        int[] array = {25,30,69,15,60,80,66};
         int largest =array[0];
        int i = 0;
        while(i < array.length){
            if (array[i] > largest) {
                largest = array[i];
            }
            i++;
        }
        System.out.println("largest Num is = " +largest);
    }
}
