import java.util.Scanner;                     //Importing Scanner from util package to accept user input

public class ii_UserInput{
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.print("Enter the price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("Enter your favourite color: ");
        String color = scanner.nextLine();
        
        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();
        
        
        System.out.println("Hello "+name+".");
        System.out.println("You are "+age+" years old.");
        System.out.println("The price of this mobile is $"+price+".");
        System.out.println("Student: "+isStudent);
        System.out.println("Your favourite color is "+color+"");
        
        if(isStudent){
            System.out.println("You are enrolled as a student.");
        }
        else{
            System.out.println("You are not enrolled.");
        }
        
        scanner.close();
    }
}