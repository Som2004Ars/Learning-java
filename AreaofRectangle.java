import java.util.Scanner;

public class AreaofRectangle {
    public static void main(String[] args){
        
        //calculate area of rectangle
        
        double length = 0;
        double breadth = 0;
        double area = 0;
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter length of rectange: ");
        length = scanner.nextDouble();
        
        System.out.print("Enter breadth of rectangle: ");
        breadth = scanner.nextDouble();
        
        area = length * breadth;
        
        System.out.println("Area of rectangle is: "+area+"sq unit");
        
        scanner.close();
    }
}