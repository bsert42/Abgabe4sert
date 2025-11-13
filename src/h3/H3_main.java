package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
float celsiusFloat=14.2f;
float fahrenheitFloat;
double celsiusDouble=14.2;
double fahrenheitDouble;
fahrenheitFloat = celsiusFloat  + 9 / 5 + 32;
System.out.println ("Float-Konvertierung:");
System.out.println (celsiusFloat + " °C = " + fahrenheitFloat + " °F");
fahrenheitDouble = celsiusDouble * 9 / 5 + 32;
System.out.println("Double-Konvertierung:");
System.out.println(celsiusDouble + " °C = " + fahrenheitDouble + " °F");
	}
}
