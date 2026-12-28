package starter.state.gumballstate;

//import java.util.Random;

public class HasQuarterState implements State {
	GumballMachine gumballMachine;
 
	public HasQuarterState(GumballMachine gumballMachine) {
		this.gumballMachine = gumballMachine;
	}
  
	@Override
	public void insertQuarter() {
		System.out.println("You can't insert another quarter");
	}
 
	@Override
	public void ejectQuarter() {
		System.out.println("Quarter returned");
		gumballMachine.setState(gumballMachine.getNoQuarterState());
	}
 
	@Override
	public void turnCrank() {
		System.out.println("You turned...");
		gumballMachine.setState(gumballMachine.getSoldState());
	}

	@Override
    public void dispense() {
        System.out.println("No gumball dispensed");
    }
    
	@Override
    public void refill(int count) { 
        System.out.println("Refill can happen only when gumballs are sold out.");

	}
 
	public String toString() {
		return "waiting for turn of crank";
	}
}
