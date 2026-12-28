package starter.decorator.starbuzz;

public class HouseBlend extends Beverage {
 
	@Override
    public String getDescription() {
		return  "House Blend Coffee";
	}

	@Override
	public double cost() {
		return .89;
	}
}

