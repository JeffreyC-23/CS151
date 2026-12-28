package starter.state.pattern;


import java.util.*;

import static org.junit.Assert.*;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Path;

/*
Finite Automata Example:
Detect if a binary number has a pair of 1’s separated by odd number of symbols.
*/

public class UnitTest {
    GumballMachine gumballMachine = new GumballMachine();

    @Before
    public void initialize() {


    }

    // After the tests, reset all the txt files back to the original
    @After
    public void cleanUp() {
        try {
        }
        catch (Exception ex) {
            System.out.println("Cleanup Files Error: " + ex);
        }
    }

    private void test(String binary, boolean expected ){ 
		boolean ok = gumballMachine.testInput ( binary ); 
			String msg = (ok)? "accepted": "rejected";
			System.out.println ( binary + " is " + msg );
		assertTrue (ok==expected);
    }


    @Test
    public void test0011(){ 
		test ("0011", true );
    }

    @Test
    public void test101011(){ 
		test ("101011", true );
    }

    @Test
    public void test001011(){ 
		test ("001011", true );
    }

    @Test
    public void test111(){ 
		test ("111", false );
    }

    @Test
    public void test011(){ 
		test ("011", false );
    }
    
    @Test
    public void test0110(){ 
		test ("0110", false );
    }

}
