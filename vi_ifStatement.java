
public class vi_ifStatement {
    public static void main(String[] args){
        //if statement = performs a block of code if its condition is true
        
        int age = -5;
        
        if(age >= 18){
            System.out.println("You are an adult.");
        }
        else if(age < 0){
            System.out.println("Really?");
        }
        else if(age == 0){
            System.out.println("You are a baby.");
        }
        else if(age >= 65){
            System.out.println("You are a senior.");
        }
        else{
            System.out.println("You are not an adult.");
        }
    }
}