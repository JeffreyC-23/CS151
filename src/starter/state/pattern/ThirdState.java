package starter.state.pattern;


/*
	xxx your codes
	xxx Implement class ThirdState
*/


public class ThirdState implements State {
    GumballMachine gumballMachine;
 
    public ThirdState(GumballMachine gumballMachine) {
		this.gumballMachine = gumballMachine;
    }
       
	@Override
	public void makeTransition(char x) {
		if (x == '0') {
            gumballMachine.setState(gumballMachine.getSecondState());
        } else if (x == '1') {
            gumballMachine.setState(gumballMachine.getFinalState());
        }
	}
 
}


