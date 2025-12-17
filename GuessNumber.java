/*	Guess the correct number */

import java.util.*;
public class GuessNumber{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		
		System.out.println("\nWelcome To Guesss Number Game");
		
		int num = random.nextInt(100);
		
		do{
			System.out.print("\nEnter the number : ");
			int n = sc.nextInt();
			
			if(n > num){
				System.out.println("Your Number is high!");
				continue;
			}
			else if(n < num){
				System.out.println("Your number is low!");
				continue;
			}
			else{
				System.out.println(n+" is the correct number. You win the game");
				System.out.println("\nDo you want to play again (yes/no)");
				sc.nextLine();
				String s = sc.nextLine();
				if(s.equalsIgnoreCase("yes")){
					num = random.nextInt(100);
					continue;
				}
				break;
			}
		}while(true);
	}
}