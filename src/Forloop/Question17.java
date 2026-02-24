package Forloop;

public class Question17 {
    public  void display(){
        for (int a=1;a<=5;a++){
            for (int t=5;t>=a;t--) {
                System.out.print(" ");
            }
            for (int i=1;i<=a;i++) {
                System.out.print("*");
            }
            System.out.println();
            }
        }

    public static void main(String[] args) {
        Question17 ma= new Question17();
         ma.display();
    }


    }

