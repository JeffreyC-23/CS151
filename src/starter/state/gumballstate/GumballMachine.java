package starter.state.gumballstate;

public class GumballMachine {
 
	// xxx machine has 4 states
	State soldOutState;
	State noQuarterState;
	State hasQuarterState;
	State soldState;
 
	State state;
	int count = 0;
 
	public GumballMachine(int numberGumballs) {
		soldOutState 	= new SoldOutState(this);
		noQuarterState 	= new NoQuarterState(this);
		hasQuarterState = new HasQuarterState(this);
		soldState 		= new SoldState(this);

		// xxx your codes

		this.count = numberGumballs;
 		if (numberGumballs > 0) {
			state = noQuarterState;
		} else {
			state = soldOutState;
		}
	}
 
    // xxx machine performs the following actions
	public void insertQuarter() {
		// xxx your codes
		state.insertQuarter();
	}
 
	public void ejectQuarter() {
		// xxx your codes
	}
 
	public void turnCrank() {
		state.turnCrank();
		state.dispense();
	}
 
    // xxx the following are private internal method
	void releaseBall() { // private method
		System.out.println("A gumball comes rolling out the slot...");
		// xxx your codes
		if (count > 0) {
			count--;
		}
	}
 
	int getCount() { 
		return count;
	}
 
	void refill(int count) {
		state.refill(count);
		this.count += count;
	}

	void setState(State state) {
		this.state = state;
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
