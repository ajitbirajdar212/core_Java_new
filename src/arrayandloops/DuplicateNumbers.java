package arrayandloops;

public class DuplicateNumbers {
    public static void main(String[] args) {
        int[] array ={3,7,6,1,8,5,8,9,2,7,5,7};
        int maxCount = 0;
        int count = 0;
        int maxRepeatedNumber = 0;
        System.out.println("Duplicate numbers of the array...");
        for(int i =0;i<array.length;i++){
            for(int j =i+1;j<array.length;j++){
                if(array[i]==array[j]){
                    count ++;
                }
            }
            if(count > maxCount){
                maxCount = count;
                maxRepeatedNumber = array[i];
            }
        }
        System.out.println(maxRepeatedNumber);
    }
}
