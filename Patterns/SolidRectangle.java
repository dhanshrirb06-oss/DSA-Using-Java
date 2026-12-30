//writing a program to print solid rectangle using nested for loop
/*
Example :

Enter the number of rows:
4
Enter the number of columns:
5
*****
*****
*****
*****

 */
import java.util.Scanner;

public class SolidRectangle{
  public static void main(String[] args){
  Scanner sc = new Scanner(System.in);
    
    // taking numbers of rows and columns from user
    System.out.println("Enter the number of rows:");
    int row = sc.nextInt();
     System.out.println("Enter the number of columns:");
    int columns = sc.nextInt();
    
    //nested for loop
    for(int i=1;i<=row;i++)  //outer for loop
    {
      for(int j=1;j<=columns;j++)  //inner for loop
      {
        System.out.print("*"); //new line after each row
      }
    }
  }
}
