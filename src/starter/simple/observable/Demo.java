package starter.simple.observable;

// package headfirst.designpatterns.observer.simple;
import  java.util.*;

public class Demo {

	public static void main(String[] args) {
		MySubject master = new MySubject();
	
		System.out.println ();
		int n = 3;
		for (int i=0; i < n; ++i ) {
			MyObserver o = new  MyObserver(master);
			System.out.println ( "Add " + o);
		}
		System.out.println ();

		int x = 100;
        ArrayList < MyObserver> observers = new ArrayList ( master) ;
		for ( Observer o: observers ) {
			master.setValue( x ); // change state/values, notifyObservers
			System.out.println ();
			master.removeObserver(o);
			x += 100 ;
		}
	}
}
