package Forloop;

public class Question15 {
    public  void display(){

        for (int y=1;y<=5;y++){
            for (int k=5;k>=y;k--){
                System.out.print("*");
            }
            for (int l=1;l<=y;l++){
                System.out.print("");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Question15 qw= new Question15();
        qw.display();
    }
}
