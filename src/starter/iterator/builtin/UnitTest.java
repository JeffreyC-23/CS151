package starter.iterator.builtin;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.io.*;
import java.util.*;

import static org.junit.Assert.*;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Before;
import org.junit.*;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Path;


public class UnitTest {
    PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
    DinerMenu dinerMenu = new DinerMenu();
	

    @Before
    public void initialize() {
        System.out.println("\n");
    }

    // After the tests, reset all the txt files back to the original
    @After
    public void cleanUp() {
    }

	public static void printTitle (String s ) {
		String line = "---------------------------------------------";
        System.out.println( line );
        System.out.println(s);
        System.out.println( line );
	}

    public static void printMenuWithIterator (Iterator<String> iterator) {
        while (iterator.hasNext()) {
            String menuItem = (String)iterator.next();
            System.out.println(menuItem);
        }
    }

	public static boolean printMenuWithEnhacedForLoop ( Menu menu ) {
		String pre = "";
		boolean ok = true;
		for ( String s : menu ) {
            System.out.println( s );
			ok = ok && (pre.compareTo(s) < 0 );
			pre = s;
		}
		return ok;
	}

    @Test
    public void testPrintDinnerMenuWithEnhacedForLoop(){
        printTitle("Cafe Lunch Menu (With Enhanced For Loop) <--- items listed in the alphabetical order");
        boolean ok = printMenuWithEnhacedForLoop( pancakeHouseMenu );
		assertTrue ( ok );
	}
    @Test
    public void testPrintPancakeHouseMenuWithEnhacedForLoop(){
        printTitle("Cafe Lunch Menu (With Enhanced For Loop) <--- items listed in the alphabetical order");
        Iterator<String> pancakeIterator = pancakeHouseMenu.createIterator();
        boolean ok = printMenuWithEnhacedForLoop( dinerMenu );
		assertTrue ( ok );
	}
    @Test
    public void testPrintPancakeHouseMenu(){
        printTitle("Cafe Dinner Menu (With While Loop) <--- items listed in the insertion order");
        Iterator<String>  pancakeHouseIterator = pancakeHouseMenu.createIterator();
        printMenuWithIterator (pancakeHouseIterator);
    }
    @Test
    public void testPrintDinnerMenu(){
        printTitle("Cafe Dinner Menu (With While Loop) <--- items listed in the insertion order");
        Iterator<String>  dinerIterator = dinerMenu.createIterator();
        printMenuWithIterator (dinerIterator);
    }
}
