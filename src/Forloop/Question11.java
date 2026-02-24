package Forloop;

import java.util.Scanner;

public class Question11 {
    private  double harmonicSeries;

    public double getHarmonicSeries() {
        return harmonicSeries;
    }

    public void setHarmonicSeries(double harmonicSeries) {
        this.harmonicSeries = harmonicSeries;
    }
    public  void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Number::");
        setHarmonicSeries(scanner.nextDouble());
    }
    public  void display() {
        double sum = 0.0;
        for (int t = 1; getHarmonicSeries() >= t; t++) {
            System.out.println("1/" + t);
            if (getHarmonicSeries() >= t) {
                System.out.println("+");

            }
            sum += 1.0 / t;
            }

            System.out.println("series of number " +getHarmonicSeries()+ "sum" + sum);

        }



    public static void main(String[] args) {
        Question11 q= new Question11();
        q.input();
        q.display();

    }
}
