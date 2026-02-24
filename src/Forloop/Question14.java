package Forloop;

public class Question14 {
    public void display() {
        int m=5;
        for (int y=1;y<=m;y++) {
            for (int x=1;x<=y;x++){
                System.out.print("*");
            }
            System.out.println(" ");

        }
        System.out.println();

    }

    public static void main(String[] args) {
        Question14 qw= new Question14();
        qw.display();
    }
}
//