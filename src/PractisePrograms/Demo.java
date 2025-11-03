package PractisePrograms;

 class Demo {
     static void Show(){
         System.out.println("Static method execute");

     }

        static{
            System.out.println("Static block executed");
        }
        {
            System.out.println("instance block executed");

        }
        void display(){
            System.out.println("method executed");
        }
        Demo()
        {
            System.out.println("Constructor call");
        }
        public static void main(String args[]){
            System.out.println("main method executed");


            Demo obj1 = new Demo();
            obj1.display();
            Demo.Show();

            Demo obj2 = new Demo();
            obj2.display();
        }










    }

// Static block executed
//main method executed
//instance block executed
//constructor call
//method executed

