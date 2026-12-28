package starter.state.gumballstate;

public interface State {
 
	// 5 state transitions
	public void insertQuarter();
	public void ejectQuarter();
	public void turnCrank();
	public void dispense();
	public void refill(int count);
}
