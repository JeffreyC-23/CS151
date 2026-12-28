//package starter.ArrayBlockingQueue.multithreading;
//
//import  java.util.Date;
//import java.util.concurrent.ArrayBlockingQueue;
//
///**
//   This class will keep putting things into the queue.
//*/
//public class ProducerRunnable implements Runnable  // xxx B same answer as that in ConsumerRunnable 
//{
//
//   private int id;
//   private ArrayBlockingQueue<String> queue = null;
//   private int count;
//   private static final int DELAY = 1000;
//
//   /**
//      Constructs the producer with a queue and count.
//      @param anId the ID of this producer
//      @param aQueue the queue that the consumer going to consume from
//      @param aCount the number of time that consumer going to consume
//   */
//   public ProducerRunnable(int anId, ArrayBlockingQueue<String> aQueue, int aCount)
//   {
//      id = anId;
//      count = aCount;
//      queue = aQueue;
//   }
//
//   @Override
//   public void run() {
//		// xxx fill in the missing codes
//      try
//      {
//         for (int i = 0; i < count && !Thread.interrupted(); i++) // xxx C: same answer as that in ConsumerRunnable 
//         {
//            // String item = new Date().toString();
//			Character ch = (char) (i+'A') ;
//      		String letter = ch.toString();
//            String item =  id + "." + letter + " " ;
//
//
//            System.out.println("Producer " + id + ": Adding " + item);
//            queue.put(item); // xxx F 
//            // Thread.sleep(DELAY);
//         }
//      }
//      catch (_________  exception) // xxx E: same answer as that in ConsumerRunnable
//      {
//      }
//   }
//}
