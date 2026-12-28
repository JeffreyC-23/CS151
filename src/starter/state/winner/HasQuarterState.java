package starter.state.winner;

import java.util.Random;

public class HasQuarterState implements State {
	// Random randomWinner = new Random(System.currentTimeMillis());
	GumballMachine gumballMachine;
	static int m_count = 0 ;
 
	public HasQuarterState(GumballMachine gumballMachine) {
		this.gumballMachine = gumballMachine;
	}
  
	public void insertQuarter() {
		System.out.println("You can't insert another quarter");
	}
 
	public void ejectQuarter() {
		System.out.println("Quarter returned");
		gumballMachine.setState(gumballMachine.getNoQuarterState());
	}
 
	public void turnCrank() {
		m_count++;
		System.out.println("You turned...");
		// int winner = randomWinner.nextInt(10);
		if ((m_count%3 == 0) && (gumballMachine.getCount() > 1)) {
			gumballMachine.setState(gumballMachine.getWinnerState());
		} else {
			gumballMachine.setState(gumballMachine.getSoldState());
		}
	}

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
