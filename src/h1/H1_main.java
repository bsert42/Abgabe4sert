package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int zone=8;
		double price=7.00;

		switch (zone) {
		case 1: 
			price=2.00;
			System.out.print ("Für " + zone + " befahrene Zone beträgt der Preis ");
			System.out.print (price + "0€");
			break;
		case 2: 
			price=2.35;
			System.out.print ("Für " + zone + " befahrene Zonen beträgt der Preis ");
			System.out.print (price + "€");
			break;
		case 3:
		case 4: 
			price=2.85;
			System.out.print ("Für " + zone + " befahrene Zonen beträgt der Preis ");
			System.out.print (price + "€");
			break;
		case 5: 
			price=3.55;
			System.out.print ("Für " + zone + " befahrene Zonen beträgt der Preis ");
			System.out.print (price + "€");
			break;
		default: 
			price=4.00;
			System.out.print ("Für " + zone + " befahrene Zonen beträgt der Preis ");
			System.out.print (price + "0€");
			break;
			}
	}

}
