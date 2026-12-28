package starter.decorator.starbuzz;

public abstract class Beverage {

	public abstract String getDescription() ;
	public abstract double cost();

    @Override
	public String toString () {
        return getDescription() + " $" + cost();
	}
}
