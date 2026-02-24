package Forloop;

import java.util.Scanner;

public class Question5 {
    private int number;

//    public Question5() {
//}

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public  void input (){
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter The Number:");
        setNumber(scanner.nextInt());
    }
    public  void display(){
        int sum=0;
        for (int a=1;getNumber()>=a;a++){
            sum=sum+a;

        }
        System.out.println("Sum of This Number: *:"+sum);
        double average=sum/getNumber();
        System.out.println("Average of this Number:* :"+average);

    }

    public static void main(String[] args) {
        Question5 qu= new Question5();
        qu.input();
        qu.display();
    }
}
