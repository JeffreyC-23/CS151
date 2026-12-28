package starter.decorator.starbuzz;

public class Milk extends CondimentDecorator {

	public Milk(Beverage beverage) {
		this.beverage = beverage;// xxx your codes
	}

	public String getDescription() {
		// xxx your codes
		StringBuffer result = new StringBuffer();
		result.append( beverage.getDescription() + ", Milk");
		return result.toString(); // xxx append ", Milk" to the original description  
	}

	public double cost() {
		// xxx your codes
		// xxx add .10 for this condiment
		return beverage.cost()+.10;
	}
}
