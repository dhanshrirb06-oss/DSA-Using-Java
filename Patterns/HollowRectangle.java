/* 
 * Hollow Rectangle
 * This program prints a hollow rectangle of stars based on user input for rows and columns.
 Example:

Enter the number of rows:
4
Enter the number of columns:
5
*****
*   *
*   *
*****

 */


import java.util.Scanner; // importing scanner class
public class HollowRectangle {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    
    // taking numbers of rows and columns from user
    System.out.println("Enter the number of rows:");
    int row = sc.nextInt();
    System.out.println("Enter the number of columns:");
    int columns = sc.nextInt();

    //nested for loop
    for(int i=1;i<=row;i++)//outer for loop
    {
      for(int j=1;j<=columns;j++)  //inner for loop
      {
        //printing stars at the boundary of rectangle
        if(i==1 || i==row || j==1 || j==columns)  //i==1 for first row, i==row for last row, j==1 for first column, j==columns for last column
        {
          System.out.print("*");
        }
        else
        {
          System.out.print(" ");  //printing space inside the rectangle
        }
      }
      System.out.println();  //new line after each row
    }
    
   } 
}
