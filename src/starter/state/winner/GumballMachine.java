package starter.state.winner;

public class GumballMachine {
 
	// machine has five states
	State soldOutState;
	State noQuarterState;
	State hasQuarterState;
	State soldState;
	State winnerState; // new state
 
	State state = soldOutState;
	int count = 0;
 
	public GumballMachine(int numberGumballs) {
		soldOutState = new SoldOutState(this);
		noQuarterState = new NoQuarterState(this);
		hasQuarterState = new HasQuarterState(this);
		soldState = new SoldState(this);
		winnerState = new WinnerState(this); // new state

		this.count = numberGumballs;
 		if (numberGumballs > 0) {
			state = noQuarterState;
		} 
	}
 
	public void insertQuarter() {
		String name = new Object(){}.getClass().getEnclosingMethod().getName();
		System.out.println ( "\n----- " + name + " -----");
		state.insertQuarter();
	}
 
	public void ejectQuarter() {
		String name = new Object(){}.getClass().getEnclosingMethod().getName();
		System.out.println ( "\n----- " + name + " -----");
		state.ejectQuarter();
	}
 
	public void turnCrank() {
		String name = new Object(){}.getClass().getEnclosingMethod().getName();
		System.out.println ( "\n----- " + name + " -----");
		state.turnCrank();
		state.dispense();
	}

	void setState(State state) {
		this.state = state;
	}
 
	void releaseBall() {
		System.out.println("A gumball comes rolling out the slot...");
		if (count > 0) {
			count = count - 1;
		}
	}
 
	int getCount() {
		return count;
	}
 
	void refill(int count) {
		String name = new Object(){}.getClass().getEnclosingMethod().getName();
		System.out.println ( "\n----- " + name + " -----");

		state.refill( count);
	}

    public State getState() {
        return state;
    }

    public State getSoldOutState() {
        return soldOutState;
    }

    public State getNoQuarterState() {
        return noQuarterState;
    }

    public State getHasQuarterState() {
        return hasQuarterState;
    }

    public State getSoldState() {
        return soldState;
    }

	// xxx add getter method for the new state
    public State getWinnerState() {
    	return winnerState;// xxx new state
    }
 
	public String toString() {
		StringBuffer result = new StringBuffer();
		result.append("\nMighty Gumball, Inc.");
		result.append("\nJava-enabled Standing Gumball Model #2004");
		result.append("\nInventory: " + count + " gumball");
		if (count != 1) {
			result.append("s");
		}
		result.append("\n");
		result.append("Machine is " + state + "\n");
		return result.toString();
	}
}
