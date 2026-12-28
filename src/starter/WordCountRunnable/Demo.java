package starter.WordCountRunnable;

import java.util.concurrent.locks.ReentrantLock;

/**
   Counts how many words in a file.
*/
import java.util.* ;

public class Demo 
{
   public static void main(String argv[]) throws InterruptedException
   {
      WordCountRunnable.combinedWordCount = 0;
	  // xxx fill in your codes
      WordCountRunnable.combinedWordCountLock = new ReentrantLock();
	  ArrayList<Thread> threads = new ArrayList<> ();
      ArrayList<String> names = new ArrayList();
      names.add("mary1.txt");
      names.add("mary2.txt");
      names.add("mary3.txt");

      for (String fn: names ) {
	     // xxx fill in your codes
         WordCountRunnable wcr = new WordCountRunnable( fn );
         Thread t = new Thread(wcr);
         t.start();
		 threads.add ( t );
      }
      // xxx fill in your codes
      for ( Thread t: threads ) {
		t.join();
	  }
      System.out.println("Combined Total: " + WordCountRunnable.combinedWordCount);
   }
}
