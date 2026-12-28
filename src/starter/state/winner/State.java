package starter.state.winner;

public interface State {
 
	// xxx 5 transitions
	public void insertQuarter();
	public void ejectQuarter();
	public void turnCrank();
	public void dispense();
	
	public void refill(int count);
}
