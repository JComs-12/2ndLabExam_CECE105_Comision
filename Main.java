package comision;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ERQueue er = new ERQueue();
		
		boolean access = true;
		
		while(access) {
			
			
		try {
			
			System.out.println("");
			System.out.println("========== Emergency Room Menu ==========");
			System.out.println("[1]ADD PATIENT "
					+ "\n[2]TREAT NEXT PATIENT "
					+ "\n[3]DISPLAY QUEUE "
					+ "\n[4]LOG-OUT");
			System.out.println("_________________________________________");
			System.out.print("Enter Choice (e.g.,[1],[2]): ");	
			int ch = sc.nextInt();
			sc.nextLine();
			
			
			switch (ch) {
			
			case 1:
				
				System.out.println("");
				System.out.println("_________________________________________");				
				System.out.print("Enter Patient name: ");
				String nme = sc.nextLine();
				System.out.println("");
							
				System.out.print("Enter Priority (1 = HIGHEST - 4 = LOWEST): ");
				int prio = sc.nextInt();
				System.out.println("");
				
				System.out.print("Enter Conditiion: ");
				String con = sc.next();
				System.out.println("");
				
				System.out.print("Enter Arrival Time: ");
				String arr = sc.next();
				System.out.println("");
				
				System.out.println("_________________________________________");				
				er.arrive(nme, prio, con, arr);
				System.out.println(nme + " patient added successfully!");
				System.out.println("_________________________________________");				
				break;
				
			case 2:
				
				er.treatNext();
				
				break;
				
			case 3:
				
				er.displayQueue();
				
				break;
				
			case 4:
				
				System.out.println("_________________________________________");				
				System.out.println("Thank You! Logging out.....");
				sc.close();
				
				break;
				
			default:
				
				System.out.println("_________________________________________");				
				System.out.println("Inavlid Input!!");
				System.out.println("_________________________________________");				
				
			
			
			}
			
			
			
		}catch (Exception e) {
			System.out.println("_________________________________________");				
			System.out.println("INVALID!!!");
			System.out.println("_________________________________________");
			System.out.println("");
			sc.next();
			
			
		}
				
			
			
		}
		
		
		

	}

}
