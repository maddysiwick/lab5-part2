import java.util.ArrayList;
import java.util.Random;
import java.util.HashMap;
/**
 * The responder class represents a response generator object. It is used
 * to generate an automatic response. This is the second version of this 
 * class. This time, we generate some random behavior by randomly selecting 
 * a phrase from a predefined list of responses.
 * 
 * @author   Michael Kölling and David J. Barnes
 * @version 7.2
 */
public class Responder
{
    private Random randomGenerator;
    private ArrayList<String> randomResponses;
    private HashMap<String,String> smartResponses;

    /**
     * Construct a Responder
     */
    public Responder()
    {
        randomGenerator = new Random();
        randomResponses = new ArrayList<>();
        smartResponses = new HashMap<>();
        fillRandomResponses();
        fillSmartResponses();
    }

    /**
     * Generate a response.
     * 
     * @return  A string that should be displayed as the response
     */
    public String generateResponse(String word) 
    {//33
        for(String keyword : smartResponses.keySet()){ 
            if(word.equals(keyword)){
                return smartResponses.get(keyword);
            }
        }
        return pickRandomResponse();
    }

    /**
     * Build up a list of default responses from which we can pick one
     * if we don't know what else to say.
     */
    private void fillRandomResponses()
    {
        randomResponses.add("That sounds odd. Could you describe this in more detail?");
        randomResponses.add("""
                      No other customer has ever complained about this before.
                      What is your system configuration?
                      """);
        randomResponses.add("I need a bit more information on that.");
        randomResponses.add("Have you checked that you do not have a dll conflict?");
        randomResponses.add("That is covered in the manual. Have you read the manual?");
        randomResponses.add("""
                      Your description is a bit wishy-washy. Have you got an expert
                      there with you who could describe this more precisely?
                      """);
        randomResponses.add("That's not a bug, it's a feature!");
        randomResponses.add("Could you elaborate on that?");
        randomResponses.add("Have you tried running the app on your phone?");
        randomResponses.add("I just checked StackOverflow - they don't know either.");
    }
    private void fillSmartResponses(){ //33
        smartResponses.put("bug","Have you tried ant poison?");
        smartResponses.put("internet","You should switch from Bell to Rogers. It worked for me.");
        smartResponses.put("slow", "Maybe try clearing some of your storage");
    }
    private String pickRandomResponse(){
        int index = randomGenerator.nextInt(randomResponses.size());
        return randomResponses.get(index);
    }
}

