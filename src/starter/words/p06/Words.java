package starter.words.p06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.*;
import java.util.stream.Stream;
import java.util.stream.Collectors;
/**
 * Complete the methods below. You may add helper methods
 * as you require.
 */
public class Words
{      
   /**
    * The noLetterRepeated method reads all of the words 
    * in filename and returns a list of all words not ending with "'s" with 
    * length of at least ten, in which no letter is repeated.
    * You may assume that filename has one word per line.
    */
   public static List<String> noLetterRepeated(String filename)
   {
      try (Stream<String> lines = Files.lines(Paths.get(filename)))
      {
	     // xxx Use only one statement with the stream processing only.
		 // xxx you must use regular expression in the first two filters
         return lines
            .filter(w -> !w.matches (".*'s$"))// xxx filter out words ending with "'s"
            .filter(w -> w.length() >= 10 ) // xxx at least 10 characters
            .filter(w -> allLettersUnique(w))
            .collect(Collectors.toList());
      }
      catch (IOException e)
      {
         return null;
      }
   }
   
   /**
    * See if every letter in a word is unique.
    * @param word the word to check.
    */
   public static boolean allLettersUnique(String word) 
   {
      // Total number of distinct codepoints == length of word
      // xxx you must use the following hints
	  // xxx Use only one statement with the stream processing only.
      return word.toLowerCase().codePoints().distinct().count() == word.length();
   }
   
   /**
    * The longestWord method takes a Stream<String> and
    * returns the longest word in the stream.
    */
   public static String longestWord(Stream<String> stream)
   {
      // xxx you must use Comparator.comparing to compose the comparator
	  // xxx Use only one statement with the stream processing only.
      return stream .max( Comparator.comparingInt(String::length)).orElse("");
   }
   
   /**
    * Given a Stream<String> and a length, 
    * returns the number of words of that length in the stream.
    */
   public static long wordCount(Stream<String> stream, int len)
   {
	 return stream.filter(w -> w.length() == len).count();
   }
}
