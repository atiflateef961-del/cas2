package Forloop;

public class Question13 {
    public  void display(){
        for (int a=1;a<4;a++){
            for (int k=1;k<10;k++) {
                System.out.print("*");
            }
            System.out.println();
        }
//        System.out.println(" ");
    }


    public static void main(String[] args) {
        Question13 qe=new Question13();
        qe.display();
    }
}
