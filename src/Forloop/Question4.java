package Forloop;

import java.util.Scanner;

public class Question4 {
    private  int number;
    public Question4(){

    }
    public  int getNumber(){
        return number;
    }
    public void setNumber(int number){
        this.number= number ;
    }
     public  void input(){
         Scanner scanner=new Scanner(System.in);
         System.out.println("Enter The NUmber:* :");
         setNumber(scanner.nextInt());
     }
     public  void display(){

       int sum=0;
       int average=0;
        for (int a=1;a<=getNumber();a++){
            System.out.println("Enter the "+a+" number: ");
            sum+=getNumber();

        }
         System.out.println("Sum of the given numbers is: " +sum);
//         System.out.println("Average of the given numbers is: "+sum/);
//        System.out.println("some of This Number:"+sum);
     }
    public static void main(String[] args) {
        Question4 question4= new Question4();
        question4.input();
        question4.display();
    }


}
