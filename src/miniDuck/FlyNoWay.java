// package headfirst.designpatterns.strategy;
package miniDuck;

public class FlyNoWay implements FlyBehavior {
	public void fly() {
		System.out.println("I can't fly");
	}
}
