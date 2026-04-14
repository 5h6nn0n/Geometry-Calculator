// 5h6nn0n, program #2: Geometry, Part B
/**
   Displays a menu and responds to the user's selection.
   Displays an error message if the user enters a number outside the range of 1-4 for menu.
   Project Date: April 17, 2024
*/
import java.util.Scanner; 

public class ShannonK_Geometry
{ 
   public static void main(String[] args) 
   {
      Scanner console = new Scanner(System.in); 
      choiceMenu();           // Displays  the choice options.
      geometryAreas(console); // Excecutes the choice options.
   }   
   public static void geometryAreas(Scanner console) 
   {
      // Prompts for user choice input.
      System.out.print("Enter your choice (1-4) : ");
      int choice = console.nextInt();
      
      // Prompts user to try again if selction is out of range.
      while (choice > 4 || choice < 1) 
      {
         System.out.print("Error: Enter 1, 2, 3, or 4: "); 
         choice = console.nextInt();
      }
      if (choice == 1) // Area of a circle.
      {
      ShannonK_Geometry.choice1(console); 
      }
      if (choice == 2) // Area of a rectangle.
      {
      ShannonK_Geometry.choice2(console);
      }
      if (choice == 3) // Area of a triangle.
      {
      ShannonK_Geometry.choice3(console); 
      }
      if (choice == 4) // Press 4 to quit.
      {
      ShannonK_Geometry.choice4(console); 
      }
   }
   // Choice 1: Displays the area of a circle.
   public static void choice1(Scanner console) 
   {
      System.out.print("What is the circle's radius? ");
      double r = console.nextDouble();
      
      System.out.println("The cirle's area is " 
                  + Geometry.circleArea(r));  
   }
   // Choice 2: Displays the area of a rectangle.   
   public static void choice2(Scanner console) 
   {
      System.out.print("What is the rectangle's length? ");
      double len = console.nextDouble();
  
      System.out.print("What is the rectangle's width? ");
      double w = console.nextDouble();
      
      System.out.println("The rectangle's area is " 
                  + Geometry.rectangleArea(len, w));
   }
   // Choice 3: Displays the area of a triangle.
   public static void choice3(Scanner console) 
   {
      System.out.print("What is the length of the triangle's base? ");
      double base = console.nextDouble();
      
      System.out.print("What is the triangle's height? ");
      double h = console.nextDouble();
      
      System.out.println("The triangle's area is " 
                  + Geometry.triangleArea(base, h));
   }   
   // Choice 4: Exits the program.   
   public static void choice4(Scanner console) 
   {
   System.out.println("Goodbye!");
   }
   // Choice Menu: Shows the selection options.
   public static void choiceMenu() 
   {
      System.out.println("Geometry Calculator \n");
      System.out.println(
           "1. Calculate the Area of a Circle \n"
         + "2. Calculate the Area of a Rectangle \n"
         + "3. Calculate the Area of a Triangle \n"
         + "4. Quit \n");
   }   
}
   
   
