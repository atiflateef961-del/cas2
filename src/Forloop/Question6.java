package Forloop;

import java.util.Scanner;

public class Question6 {
     private  int number;
     int cube;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public  void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter The Number: :");
        setNumber(scanner.nextInt());
    }
    public  void display() {

        for (int a=1; getNumber() >= a;a++) {
//            System.out.println(cube);

        }
        int cube = getNumber() * getNumber() * getNumber();
        System.out.println(cube);
    }

    public static void main(String[] args) {
        Question6 question6= new Question6();
        question6.input();
        question6.display();
    }

    }

