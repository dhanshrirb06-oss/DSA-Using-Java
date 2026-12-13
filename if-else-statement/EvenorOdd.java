// This example checks whether a number is even or odd using the modulus (%) operator

import java.util.Scanner;
public class EvenorOdd{
  public static void main(String []args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a number: ");
    int  n = sc.nextInt();

    if(n%2==0){
      System.out.println(" Number is Even. ");
    }
    else{
      System.out.println("Number is Odd. ");
    }
      
  }
}
