package Forloop;

import java.util.Scanner;

public class Question7 {
    private int number ;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }


    public void input(){
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter the Number::");
        setNumber(scanner.nextInt());
    }
    public  void  display() {
        for (int a = 1; a <= 10; a++) {
            System.out.println("Table of this number:" + a * number);
        }
    }

    public static void main(String[] args) {
        Question7 question7= new Question7();
        question7.input();
        question7.display();

    }
}
