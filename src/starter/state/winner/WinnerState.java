package starter.state.winner;

public class WinnerState implements State {
    GumballMachine gumballMachine;
	String msg1 = "Please wait, we're already giving you a Gumball";
	String msg2 = "Turning again doesn't get you another gumball!";
	String msg3 = "YOU'RE A WINNER! You got two gumballs for your quarter";
	String msg4 = "Oops, out of gumballs!";
	String msg5 = "Refill can happen only when gumballs are sold out." ;
 
    public WinnerState(GumballMachine gumballMachine) {
		this.gumballMachine = gumballMachine;
    }
 
	@Override
	public void insertQuarter() {
		// xxx your code
		// xxx fill in either msg1, msg2, msg3, msg4, or msg5
		System.out.println(msg1);
	}
 
	@Override
	public void ejectQuarter() {
		// xxx your code
		// xxx fill in either msg1, msg2, msg3, msg4, or msg5
		System.out.println( "Sorry, you already turned the crank");
	}
 
	@Override
	public void turnCrank() {
		// xxx your code
		// xxx fill in either msg1, msg2, msg3, msg4, or msg5
		System.out.println(msg2);
	}
 
	@Override
	public void dispense() {
		gumballMachine.releaseBall();
        if (gumballMachine.getCount() == 0) {
            System.out.println(msg4);
            gumballMachine.setState(gumballMachine.getSoldOutState());
        } else {
            gumballMachine.releaseBall();
            System.out.println(msg3);
            if (gumballMachine.getCount() > 0) {
                gumballMachine.setState(gumballMachine.getNoQuarterState());
            } else {
                System.out.println(msg4);
                gumballMachine.setState(gumballMachine.getSoldOutState());
            }
        }
    }

 
	@Override
	public void refill(int count) { 
		// xxx fill in either msg1, msg2, msg3, msg4, or msg5
		System.out.println(msg5);
	}

	@Override
	public String toString() {
		return msg3 ;
	}
}
