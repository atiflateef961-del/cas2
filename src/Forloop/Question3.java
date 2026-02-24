package Forloop;

import java.util.Scanner;

public class Question3 {
    public Question3() {
    }

    private int number;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number:::");
        setNumber(scanner.nextInt());
    }

    public void display() {
        int sum = 0;
        for (int t = 1; number >= t; t++) {
            sum += t;

        }
//        System.out.println("the sum of natural number::" + number + "term==**+" + sum);

        if (number > 0) {
            System.out.println("natural number " + number);
            System.out.println();
            System.out.println("the sum of natural number::" + number + "term==**+" + sum);
        } else {
            System.out.println("enter the positive and number that are greater then 0 ");



    }




    }

    public static void main(String[] args) {
        Question3 q= new Question3();
        q.input();
        q.display();
    }

}


