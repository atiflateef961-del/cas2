package Forloop;

import java.util.Scanner;

public class Question1 {
    public int number;

    public Question1() {
    }
    public void display(){
        Scanner scanner= new Scanner(System.in);
        for (int t=1;t<=10;t++){
            System.out.print(t+" ");
        }

    }

    public static void main(String[] args) {
        Question1 qu=new Question1();
        qu.display();
    }
}
