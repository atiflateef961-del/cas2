package Forloop;

import java.io.FilterOutputStream;
import java.util.Scanner;

public class Question8 {
    private int number;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Number::");
        setNumber(scanner.nextInt());
    }

    public void disPlay() {
       int sum=0;

        for (int a =1;getNumber()>=a;sum=sum+a,a++){
//            System.out.println(sum);



        }
        System.out.println("sum OF The Number "+sum);
        if (sum%2==0){
            System.out.println("The NUmber Is Even");
        }
        else {
            System.out.println(" NOt A Even Number:: ");
        }
    }

    public static void main(String[] args) {
        Question8 question8= new Question8();
        question8.input();
        question8.disPlay();
    }

}










