//package starter.ArrayBlockingQueue.multithreading;
//
//import java.util.concurrent.ArrayBlockingQueue;
//
///**
//   This class will keep removing things from the queue
//*/
//// xxx fill in the missing codes
//public class ConsumerRunnable implements Runnable  // xxx B 
//{
//   private int id;
//   private ArrayBlockingQueue<String> queue;
//   private int count;
//   private static final int DELAY = 1000;
//
//   /**
//      Constructs the consumer with a queue and count.
//      @param anId the ID of this producer
//      @param aQueue the queue that the consumer going to consume from
//      @param aCount the number of time that consumer going to consume
//   */
//   public ConsumerRunnable(int anId, ArrayBlockingQueue<String> aQueue, int aCount)
//   {
//      id = anId;
//      count = aCount;
//      queue = aQueue;
//   }
//
//   @Override
//   public void run() {
//		// xxx fill in the missing codes
//      try {
//         for (int i = 0; i < count &&  !Thread._________ (); i++) // xxx C
//         {
//            System.out.println("Consumer " + id + ": Removing " + queue._________ ()); // xxx D  
//            // Thread.sleep(DELAY);
//         }
//      }
//      catch (_________  exception) // xxx E
//      {
//      }
//   }
//}
