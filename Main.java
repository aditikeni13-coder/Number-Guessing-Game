import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Number Guessing Game!");

  int number = (int)(Math.random()*100)+1;
      int guess;

for(int i = 1; i<=100; i++){
      System.out.println("Enter any number:");
      guess = sc.nextInt();
      
      if(guess == number){
        System.out.println("Correct Guess!");
        System.out.println(" You won in " + i + " attempts! ");
        break;
      }
      else if(guess>100 || guess<1){
        System.out.println("Invalid input!");
      }
      
      else if(guess>number){
        System.out.println("Too High!");
      }
      
      else{
        System.out.println("Too Low!");
      }
}
   sc.close();   
      
    }
}
