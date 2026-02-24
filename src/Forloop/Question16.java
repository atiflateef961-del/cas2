package Forloop;

public class Question16 {
    public  void display(){
        for (int a=1;a<=5;a++){
            for (int g=5;g>=a;g--){
                System.out.print("*");
            }
            System.out.println(" ");

        }
        System.out.println();


    }

    public static void main(String[] args) {
        Question16 re=new Question16();
        re.display();
    }
}
