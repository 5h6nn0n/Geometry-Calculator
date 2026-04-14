// 5h6nn0n, program #2: Geometry, Part A
/** 
   Geometry Class using static methods. 
   Displays an error message if negative values are used.
*/
import java.util.Scanner; 

public class Geometry 
{
   /**
      Calculates the area of a circle.
      @param r The radius of a circle.
      @return The area of a circle.
   */
   public static double circleArea(double r) 
   {
      Scanner keyboard = new Scanner(System.in);
      // Condition prompts an error for negative values entered 
      // and allows the user to try again.
      while (r < 0) 
      {
         System.out.print("Error: Enter a postive value for Radius: ");
         r = keyboard.nextDouble();
      }
   return Math.PI * Math.pow(r, 2);
   }
   /**
      Calculates the area of a rectangle.
      @param len The length of a rectangle.
      @param w The width of a rectangle.
      @return The area of a rectangle.
   */
   public static double rectangleArea(double len, double w) 
   {
      Scanner keyboard = new Scanner(System.in);
      // Condition prompts an error for negative values entered 
      // and allows the user to try again.
      while (len < 0) 
      {
         System.out.println("Error: Enter a positive value for Length: "); 
         len = keyboard.nextDouble();
      }
      while (w < 0) 
      {
         System.out.println("Error: Enter a positive value for Width: ");
         w = keyboard.nextDouble(); 
      }
   return len * w;
   }
   /**
      Calculates the area of a triangle.
      @param base The base of a triangle.
      @param h The h of a triangle.
      @return The area of a triangle.
   */
   public static double triangleArea(double base, double h) 
   {
      Scanner keyboard = new Scanner(System.in);
      // Condition prompts an error for negative values entered 
      // and allows the user to try again.
      while (base < 0) 
      {
         System.out.println("Error: Enter a positive value for Base: "); 
         base = keyboard.nextDouble();
      }
      while (h < 0) 
      {
         System.out.println("Error: Enter a positive value for Height: ");
         h = keyboard.nextDouble();
      }   
   return base * h * 0.5;
   }
}