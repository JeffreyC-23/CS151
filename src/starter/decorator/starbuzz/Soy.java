package starter.decorator.starbuzz;

public class Soy extends CondimentDecorator {

	public Soy(Beverage beverage) {
		this.beverage = beverage;// xxx your codes

	}
		// xxx append ", Soy" to the given description  
		// xxx add .15 for this condiment
	public String getDescription() {
		// xxx your codes
		StringBuffer result = new StringBuffer();
		result.append( beverage.getDescription() + ", Soy");
		return result.toString(); // xxx append "
	}

	public double cost() {
		// xxx your codes
		
		return beverage.cost()+.15;
	}

}
