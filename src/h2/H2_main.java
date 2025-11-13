package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean x=false;
		boolean y=false;
		boolean a=false;
		boolean b=false;
		boolean c=false;
		int input=0;
		if (input==10 || input==11) {
			x=true;
		} else {
			x=false;
		} 
		if (input==11 || input==1) {
			y=true;
		} else {
			y=false;
		}
		if (x==true && y==true ) {
			a=true;
		} else {
			a=false;
			}
		if ((x==true || !(x==y)) || (x==true && !(x=y))) {
			b=true;
		} else {
			b=false;
			}
		if (x==true && y==true) {
			c=false;
		} else if (x==true && y==false) {
			c=true;
			} else if (x==false && y==true) {
			c=false;
					} else if (x==false && y==false) {
					c=true;
					}
		System.out.println ("x hat den Wert: " + x);
		System.out.println ("y hat den Wert: " + y);
		System.out.println ("a hat den Wert: " + a);
		System.out.println ("b hat den Wert: " + b);
		System.out.println ("c hat den Wert: " + c);
	}
}
