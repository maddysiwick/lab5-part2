import java.util.Scanner;
import java.util.HashSet;
import java.util.Arrays;
/**
 * InputReader reads typed text input from the standard text terminal. 
 * The text typed by a user is then chopped into words, and a set of words 
 * is provided.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 7.0
 */
public class InputReader
{
    private Scanner reader;

    /**
     * Create a new InputReader that reads text from the text terminal.
     */
    public InputReader()
    {
        reader = new Scanner(System.in);
    }

    /**
     * Read a line of text from standard input (the text terminal),
     * and return it as a set of words.
     *
     * @return  A set of Strings, where each String is one of the 
     *          words typed by the user
     */
    public HashSet getInput()
    {
        // print prompt
        System.out.print("> ");         
        String[] inputLine = reader.nextLine().split("\s");
        HashSet<String> input = new HashSet(Arrays.asList(inputLine)); //37
        return input;
    }
}
