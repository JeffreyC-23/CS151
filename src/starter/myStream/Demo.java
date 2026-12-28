package starter.myStream;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.*;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.stream.*;

import java.nio.file.Files;
import java.nio.file.Paths;

// xxx you can only add your codes at the spefified area.
// xxx you get 0 points if any give codes are changed.

    class MyAccept extends ArrayList<String> implements Consumer<String> {
		// xxx your codes
		// xxx hints: MyAccept also extends ArrayList<String>

		@Override
		public void accept (String string) {
			this.add(string);
		}
	}

	class MyApply implements Function<String,String > {
		// xxx your codes
		@Override
	    public String apply(String string) {
	        return string.toUpperCase();
	    }
	}

	class MyTest implements Predicate<String> {
		int m_d;
		// xxx your codes
		public MyTest(int m_d) {
	        this.m_d = m_d;
	    }
		
		@Override
	    public boolean test(String string) {
	        return string.length() == m_d;
	    }
	}

	class MyComparator  implements Comparator<String > {
    	int   m_d ;
		// xxx your codes
    	
    	public MyComparator(int m_d) {
            this.m_d = m_d;
        }
    	@Override
        public int compare(String string1, String string2) {
            if (string1.length() > m_d && string2.length() > m_d) {
                return Character.compare(string1.charAt(m_d), string2.charAt(m_d));
            } else {
                return string1.compareTo(string2);
            }
        }
	}

// xxx do not change any codes below
public class Demo {
   public static void main(String[] args) throws IOException {

        // MyAccept also extends ArrayList<String>
		MyAccept wordList = new MyAccept ();
		
		String fn = "src/starter/myStream/test.txt" ;
		try (Stream<String> lines = Files.lines(Paths.get( fn ))) {
			lines.forEach ( wordList );
		}

	  String ansKey = "CHAD, CUBA, FIJI, GUAM, IRAN, IRAQ, LAOS, MALI, NIUE, OMAN, PERU, TOGO";
	  String result = 
      wordList.stream()       // all collections have method stream()
         .filter( new MyTest (4) )
		 .sorted( new MyComparator(3) )
		 .sorted( new MyComparator(2) )
		 .sorted( new MyComparator(1) )
		 .sorted( new MyComparator(0) )
         .map( new MyApply() ) 
		 .collect(Collectors.joining(", "));
	  ;

	  if ( ansKey.equals(result) ) {
         System.out.println( "Test Went Okay!!!");
         System.out.println(result);
	  } else {
         System.out.println( "Test Failed!!!");
	  }
	  
   }
}

