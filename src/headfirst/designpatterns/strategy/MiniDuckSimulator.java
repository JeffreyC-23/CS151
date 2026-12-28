package headfirst.designpatterns.strategy;

import java.util.*;

public class MiniDuckSimulator {
 
	public static void printTitle(String msg) {
		int n = 50;
		System.out.println ("-".repeat (n) );
		System.out.println ("My " + msg + " fly and quack behaviors");
		System.out.println ("-".repeat (n) );
	}
	public static void main(String[] args) {

		// xxx: your codes below
		System.out.println ("Jeffrey Castro (014384669)");
 
        // xxx create 2 behaviors
		// xxx use the java lambda expression
		// xxx hints: https://www.w3schools.com/java/java_lambda.asp
		// xxx hints: https://www.geeksforgeeks.org/lambda-expressions-java-8/
		// xxx: your codes below

		FlyBehavior myFly = () -> System.out.println("I fly in a new way taught by Jeffrey Castro");  // xxx your codes
		QuackBehavior mySqueak = () -> System.out.println("I quack in a new way taught by Jeffrey Castro"); // xxx your codes

				
        // xxx create 4 duck objects: model,mallard, decoy, rubberDuckie
        // xxx your codes
			MallardDuck mallard = new MallardDuck();
			ModelDuck model = new ModelDuck();
			DecoyDuck decoy = new DecoyDuck();
			RubberDuck rubberDuckie = new RubberDuck();
				
        // xxx put the 4 duck objects in a java List
		List<Duck> ducks = List.of(model, mallard , decoy, rubberDuckie);// xxx your codes

		printTitle ( "original") ;

		for (Duck d: ducks ) {
			// xxx your codes
			d.display();
			d.performFly();
			d.performQuack();
			
		}
		
		for (Duck d: ducks ) {
			// xxx your codes
			d.setFlyBehavior(myFly);;
			d.setQuackBehavior(mySqueak);
		
		}
		printTitle ( "new") ;

		for (Duck d: ducks ) {
			// xxx your codes
			d.display();
			d.performFly();
			d.performQuack();
		}

	}
}
