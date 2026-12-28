// package headfirst.designpatterns.strategy;
package miniDuck;

public class Quack implements QuackBehavior {
	@Override
	public void quack() {
		System.out.println("Quack");
	}
}
