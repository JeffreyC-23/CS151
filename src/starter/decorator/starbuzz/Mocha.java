package starter.decorator.starbuzz;

public class Mocha extends CondimentDecorator {
	public Mocha(Beverage beverage) {
		this.beverage = beverage;// xxx your codes
	}
 
	@Override
	public String getDescription() {
		// xxx your codes
		StringBuffer result = new StringBuffer();
		result.append( beverage.getDescription()+ ", Mocha");
		return result.toString();// xxx append ", Mocha" to the original description  
	}
 
	@Override
	public double cost() {
		// xxx add .20 for this condiment
		
		return beverage.cost()+.20;
	}
}
