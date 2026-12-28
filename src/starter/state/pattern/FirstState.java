package starter.state.pattern;


/*
	xxx your codes
	xxx Implement class FirstState
*/

public class FirstState implements State {
    GumballMachine gumballMachine;
 
    public FirstState(GumballMachine gumballMachine) {
		this.gumballMachine = gumballMachine;
    }
       
	@Override
	public void makeTransition(char x) {
		if (x == '0') {
            gumballMachine.setState(gumballMachine.getSecondState());
        } else if (x == '1') {
            gumballMachine.setState(gumballMachine.getFirstState());
        }
	}
 
}


