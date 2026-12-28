package starter.factory.pizzaf;
// package headfirst.designpatterns.factory.pizzaaf;

public class CaliforniaPizzaStore extends PizzaStore {
 
    CaliforniaPizzaStore () {
		// xxx your codes
		super ( new CaliforniaPizzaIngredientFactory());
    }

}
