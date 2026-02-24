package Forloop;

import java.util.Scanner;

public class Question10 {
    private  int number;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public  void input(){
        Scanner scanner= new Scanner(System.in);
        System.out.print( "Enter The Number:");
        setNumber(scanner.nextInt());

    }
    public void Display(){
        int sum=0;
        for (int n=1;getNumber()>=n;sum+=1.0/n,n++){

        }
        System.out.println("1/"+sum);
    }

    public static void main(String[] args) {
        Question10 question10= new Question10();
        question10.input();
        question10.Display();
    }
}
