package Forloop;

import java.util.Scanner;

public class Question2 {
    private  int number ;
    Scanner scanner= new Scanner(System.in);

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public  void input(){
        System.out.println("enter the number:");
        setNumber(scanner.nextInt());
    }
    public  void display(){

    }

    public static void main(String[] args) {
        Question2 question2=new Question2();
       question2.input();
       question2.display();
    }



}
