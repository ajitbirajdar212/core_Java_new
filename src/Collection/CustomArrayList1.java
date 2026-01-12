package Collection;
public class CustomArrayList1{
    private int[] arr;
    private int size = 0;

    CustomArrayList1(){
        arr = new int[5];


    }
    public void add(int value){
        if(size == arr.length){
            grow();

        }
        arr[size] = value;
        size++;
    }
    public int get (int index){
        if(index >= size){
            throw new IndexOutOfBoundsException();

        }
        return arr[index];
    }
    private void grow(){
        int[] newArr = new int [arr.length *2];
        for(int i = 0;i < arr.length;i++){
            newArr[i] = arr[i];
        }
        arr = newArr;
    }
    public void print(){
        for(int i = 0;i< size;i++){
            System.out.println(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        CustomArrayList1 list = new CustomArrayList1();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.print();


    }

}




