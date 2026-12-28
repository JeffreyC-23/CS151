package starter.state.winner;

public class SoldState implements State {
    GumballMachine gumballMachine;
 
	// CTOR  
    public SoldState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }
       
	@Override
	public void insertQuarter() {
		System.out.println("Please wait, we're already giving you a gumball");
	}
 
	@Override
	public void ejectQuarter() {
		System.out.println("Sorry, you already turned the crank");
	}
 
	@Override
	public void turnCrank() {
		System.out.println("Turning twice doesn't get you another gumball!");
	}
 
	@Override
	public void dispense() {
		gumballMachine.releaseBall();
		if (gumballMachine.getCount() > 0) {
			gumballMachine.setState(gumballMachine.getNoQuarterState());
		} else {
			System.out.println("Oops, out of gumballs!");
			gumballMachine.setState(gumballMachine.getSoldOutState());
		}
	}
	
	@Override
	public void refill(int count) { 
        System.out.println("Refill can happen only when gumballs are sold out.");
	}

 
	@Override
	public String toString() {
		return "dispensing a gumball";
	}
}
