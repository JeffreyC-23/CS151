package starter.state.machine;


import java.util.*;
/*
Finite Automata Example:
Detect if a binary number has a pair of 1’s separated by odd number of symbols.
*/
public class GumballMachineTestDrive {

	public static void main(String[] args) {
		GumballMachine gumballMachine = new GumballMachine();

		System.out.println(gumballMachine);

		List<String> arr = Arrays.asList ( "01", "0011", "10111", "010010001","001001001" );
		for (String str: arr ) {
			gumballMachine.testInput (str );
		}
	}
}
