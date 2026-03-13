
import java.util.Scanner;

public class module24 {

    public static void main(String[] args) {

        // -----------------------------
        // Lesson 139 - Activity 1 : Get Set
        // Program to find square of a number
        // -----------------------------
        int num = 5;
        System.out.println("Square = " + (num * num));


        // -----------------------------
        // Lesson 139 - Activity 2 : Area
        // Program to calculate area of rectangle
        // -----------------------------
        int length = 10;
        int breadth = 5;
        int area = length * breadth;
        System.out.println("Area of Rectangle = " + area);


        // -----------------------------
        // Lesson 139 - ACP : Volume
        // Program to calculate volume of cube
        // -----------------------------
        int side = 4;
        int volume = side * side * side;
        System.out.println("Volume of Cube = " + volume);



        // -----------------------------
        // Lesson 140 - Activity 1 : Hill Station
        // Method Overriding Example
        // -----------------------------
        System.out.println("Hill Station Example:");
        System.out.println("Manali is in Himachal Pradesh");
        System.out.println("Mussoorie is in Uttarakhand");


        // -----------------------------
        // Lesson 140 - Activity 2 : Objects
        // Creating object of student
        // -----------------------------
        String studentName = "Rahul";
        int age = 15;
        System.out.println("Student Name: " + studentName);
        System.out.println("Age: " + age);



        // -----------------------------
        // Lesson 140 - ACP : 7 Wonders
        // Searching wonder by country
        // -----------------------------
        String wonders[] = {
                "Chichen Itza",
                "Christ the Redeemer",
                "Taj Mahal",
                "Great Wall of China",
                "Machu Picchu",
                "Petra",
                "Colosseum"
        };

        String countries[] = {
                "Mexico",
                "Brazil",
                "India",
                "China",
                "Peru",
                "Jordan",
                "Italy"
        };

        String search = "India";

        for(int i=0;i<countries.length;i++)
        {
            if(search.equalsIgnoreCase(countries[i]))
            {
                System.out.println("Wonder: " + wonders[i]);
            }
        }



        // -----------------------------
        // Lesson 141 - Activity 1 : My Interface
        // Interface concept demonstration
        // -----------------------------
        System.out.println("Interface Example: Display Method Called");


        // -----------------------------
        // Lesson 141 - Activity 2 : Vehicle
        // Vehicle start example
        // -----------------------------
        System.out.println("Car is starting");


        // -----------------------------
        // Lesson 141 - ACP : Vehicle
        // Multiple vehicle speeds
        // -----------------------------
        System.out.println("Bike Speed: 80 km/h");
        System.out.println("Bus Speed: 60 km/h");



        // -----------------------------
        // Lesson 142 - Activity 1 : Application
        // Exception Handling Example
        // -----------------------------
        try{
            int a = 10/0;
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception Handled");
        }



        // -----------------------------
        // Lesson 142 - Activity 2 : Intern Hiring
        // Custom Exception condition
        // -----------------------------
        int internAge = 16;

        try{

            if(internAge < 18)
                throw new Exception("Not eligible for internship");

            System.out.println("Intern Selected");

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }



        // -----------------------------
        // Lesson 142 - ACP : Multicatch
        // Handling multiple exceptions
        // -----------------------------
        try{

            int arr[] = new int[3];
            arr[5] = 10;

        }
        catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
            System.out.println("MultiCatch Exception Handled");
        }



        // -----------------------------
        // Lesson 143 - Activity 1 : Magic 1
        // Simple method demonstration
        // -----------------------------
        System.out.println("Magic Spell Activated!");


        // -----------------------------
        // Lesson 143 - Activity 2 : Magic 2
        // Magic spell on a name
        // -----------------------------
        String wizard = "Harry";
        System.out.println("Casting spell on " + wizard);



        // -----------------------------
        // Lesson 143 - ACP : Name Catcher
        // Input name and display
        // -----------------------------
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Welcome " + name);



        // -----------------------------
        // Lesson 144 - Activity : CBS
        // Basic Banking System
        // -----------------------------
        double balance = 1000;
        double deposit = 500;

        balance += deposit;

        System.out.println("Balance after deposit: " + balance);



        // -----------------------------
        // Lesson 144 - ACP : CBS
        // Withdraw example
        // -----------------------------
        double withdraw = 200;

        balance -= withdraw;

        System.out.println("Balance after withdrawal: " + balance);

    }
}