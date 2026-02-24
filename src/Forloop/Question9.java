package Forloop;

import java.security.PublicKey;
import java.util.Scanner;

public class Question9 {
    private  int number;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public  void input(){
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter The Number:");
        setNumber(scanner.nextInt());
    }
    public  void Display(){
        int sum=0;
        for (int a=1;getNumber()>=a;sum=sum+a,a++){

        }
        System.out.println(sum);
        if (sum%2!=0){
            System.out.println("Number Is Odd::"+sum);
        }
        else {
            System.out.println("Not A Odd Number::");
        }

    }

    public static void main(String[] args) {
        Question9 q=new Question9();
        q.input();
        q.Display();
    }
}
