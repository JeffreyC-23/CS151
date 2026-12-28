package starter.state.machine;

public class SecondState implements State {
	GumballMachine gumballMachine;
	private int count = 0;

	public SecondState(GumballMachine gumballMachine) {
		this.gumballMachine = gumballMachine;
	}

	@Override
	public void makeTransition(char x) {
		if (x == '0') {
			count++;
		} else if (x == '1') {
			if (count % 2 == 1) {
				gumballMachine.setState(gumballMachine.getThirdState());
			} else {
				gumballMachine.setState(gumballMachine.getFirstState());
			}
			count = 0;
		}
	}
}
