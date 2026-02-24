package Forloop;

public class Question19 {
    public void display(){



        for (int b = 1; b <= 5; b++) {
            int cont =(b*2)-1;
            for (int c=0;c<cont;c++) {
                System.out.print(b);
            }
            System.out.println ();
        }
    }

    public static void main(String[] args) {
        Question19 wa= new Question19();
        wa.display();
    }
}
