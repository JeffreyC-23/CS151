package starter.state.pattern;


/*
	xxx your codes
	xxx Implement class SecondState
*/


public class SecondState implements State {
    GumballMachine gumballMachine;
 
    public SecondState(GumballMachine gumballMachine) {
this.gumballMachine = gumballMachine;
}
       
	@Override
	public void makeTransition(char x) {
		if (x == '0') {
			gumballMachine.setState(this);
		} else if (x == '1') {
			gumballMachine.setState(gumballMachine.getFinalState());
		}}
 
}


