package Forloop;

public class Question18 {
    public  void display(){
       for (int n= 1;n<=5;n++) {
           for (int b=1;b<=n;n++){
               System.out.print("*");

           }
           for (int y=5;y<=n;y--){
               System.out.print("*");
           }
           System.out.println();
       }
    }

    public static void main(String[] args) {
        Question18 bm= new Question18();
        bm.display();
    }
}
