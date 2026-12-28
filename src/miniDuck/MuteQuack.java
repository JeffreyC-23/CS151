// package headfirst.designpatterns.strategy;
package miniDuck;

public class MuteQuack implements QuackBehavior {
	public void quack() {
		System.out.println("<< Silence >>");
	}
}
