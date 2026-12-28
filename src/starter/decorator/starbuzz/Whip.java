package starter.decorator.starbuzz;
 
public class Whip extends CondimentDecorator {
	public Whip(Beverage beverage) {
		this.beverage = beverage;// xxx your codes
	}
 
		// xxx your codes
		// xxx append ", Whip" to the original description  
		// xxx add .10 for this condiment
	public String getDescription() {
		// xxx your codes
		StringBuffer result = new StringBuffer();
		result.append( beverage.getDescription() + ", Whip");
		return result.toString(); // xxx append ", Milk" to the original description  
	}

	public double cost() {
		// xxx your codes
		// xxx add .10 for this condiment
		return beverage.cost()+.10;
	}
}
