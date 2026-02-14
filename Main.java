import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;


public class Main {
	static void waiting() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	static void clearConsole() {
		try {
			if( System.getProperty("os.name").contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} else {
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	static void inter() {
		System.out.println("==================================");
		System.out.println("		To-do List			  ");
		System.out.println("==================================");
		System.out.println("1 - Create a new note");
		System.out.println("2 - List all");
		System.out.println("3 - Edit Note");
		System.out.println("4 - Remove");
		System.out.println("5 - quit");
	}

	public static void main(String[] args ) {
		int ui = 0;
		int index = 1;
		String notes;
		ArrayList<String> arrayL = new ArrayList<>(10);
		arrayL.add("");

		Scanner scan = new Scanner(System.in);

		while( true ){
			inter();
			ui = scan.nextInt();
			scan.nextLine();

			switch ( ui ) {
				case 1 :
					if( index <= arrayL.size() || index >= arrayL.size()  ) {
						System.out.print("Create a new note: ");
						notes = scan.nextLine();
						arrayL.add( notes );
						index++; 
					} else {
						System.out.println("List Full");
					}
					clearConsole();
					break;

				case 2 :
					index = 1;
					for( String j : arrayL ) {
						if( j != null && j != "" ) {
							System.out.println( "Note " + index + " : " + j );
							index++;
						}
					}
					waiting();
					clearConsole();
					break;
				case 3 :
					index = 1;
					for( String j : arrayL ) {
						if( j != null && j != "" ) {
							System.out.println( "Note " + index + " : " + j );
							index++;
						}
					}
					System.out.println("Qual note vc quer editar ? ");
					int edit = scan.nextInt();
					notes = scan.nextLine();
					arrayL.set( edit, notes );

					waiting();
					clearConsole();
					break;

				case 4 :
					index = 1;
					for( String j : arrayL ) {
						if( j != null && j != "" ) {
							System.out.println( "Note " + index + " : " + j );
							index++;
						}
					}
					System.out.println("Qual note vc quer remover ? ");
					int r = scan.nextInt();
					arrayL.remove( r );

					waiting();
					clearConsole();
					break;

				case 5 :
					System.out.println("Exit....");
					return;

				default :
					System.out.println("Value Invalid");
					break;
			}
		}		
	}
}