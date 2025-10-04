import java.util.ArrayList;
import java.util.Random;
import java.util.HashMap;
import java.util.HashSet;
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
    private HashMap<String,String> randomResponses;
    private HashMap<ArrayList<String>,String> smartResponses;
    private String lastRandomResponse;

    /**
     * Construct a Responder
     */
    public Responder()
    {
        randomGenerator = new Random();
        randomResponses = new HashMap<>();
        smartResponses = new HashMap<>();
        lastRandomResponse = "000";
        fillRandomResponses();
        fillSmartResponses();
    }

     /**
     * Generate a response from a given set of input words.
     * 
     * @param words  A set of words entered by the user
     * @return       A string that should be displayed as the response
     */
    public String generateResponse(HashSet<String> words) 
    {//33
        HashMap<ArrayList<String>,Integer> options = new HashMap<>();
        for(String word : words){  //37
            for(ArrayList<String> key : smartResponses.keySet()){
                if(key.contains(word)){
                    if(options.putIfAbsent(key,new Integer(1))!=null){
                        options.replace(key,new Integer(options.get(key).intValue()+1));
                    }
                }       
            }
        }
        ArrayList<String> bestFit = null;
        int mostMatched = 0;
        for(ArrayList<String> key : options.keySet()){
            if(options.get(key)>mostMatched){
                bestFit = key;
                mostMatched = options.get(key).intValue();
            }
        }
        if(bestFit != null){
            return smartResponses.get(bestFit);
        }
        return pickRandomResponse(words);
    }

    /**
     * Build up a map of default responses from which we can pick one
     * if we don't know what else to say, or if it's associated to a general keyword such as "why", choose one bases off that
     */
    private void fillRandomResponses()
    {
        randomResponses.put("1","That sounds odd. Could you describe this in more detail?");
        randomResponses.put("why","""
                      No other customer has ever complained about this before.
                      What is your system configuration?
                      """);
        randomResponses.put("2","I need a bit more information on that.");
        randomResponses.put("3","Have you checked tha`t you do not have a dll conflict?");
        randomResponses.put("how","That is covered in the manual. Have you read the manual?");
        randomResponses.put("4","""
                      Your description is a bit wishy-washy. Have you got an expert
                      there with you who could describe this more precisely?
                      """);
        randomResponses.put("5","That's not a bug, it's a feature!");
        randomResponses.put("6","Could you elaborate on that?");
        randomResponses.put("7","Have you tried running the app on your phone?");
        randomResponses.put("8","I just checked StackOverflow - they don't know either.");
    }
     /**
     * Enter all the known keyword lists and their associated responses
     * into our response map.
     */
    private void fillSmartResponses(){ //33
        
        smartResponses.put(createList("bug buggy".split("\s")),"Have you tried ant poison?"); //40, I know this type of string splitting 
        //isnt very efficient, but working with arrays directly didnt seem to work
        smartResponses.put(createList("internet wifi".split("\s")),"You should switch from Bell to Rogers. It worked for me.");
        smartResponses.put(createList("slow".split("\s")),"Maybe try clearing some of your storage.");
        smartResponses.put( createList("mac apple bug".split("\s")),"""
                        This is a known bug to do with the Mac operating system. Please
                        report it to Apple. There is nothing we can do about this.
                        """);
        smartResponses.put(createList("expensive cost".split("\s")), 
                        """
                        The cost of our product is quite competitive. Have you looked around
                        and really compared our features?
                        """);
        smartResponses.put(createList("installation install".split("\s")), 
                        """
                        The installation is really quite straight forward. We have tons of
                        "wizards that do all the work for you. Have you read the installation
                        instructions?
                        """); //38
    }
    /**
     * Randomly select and return one of the default responses.
     * @return     A random default response
     */
    private String pickRandomResponse(HashSet<String> input){ //39
        for(String word : input){
            if(randomResponses.containsKey(word)){
                return randomResponses.get(word);
            }
        }
        String current = lastRandomResponse;
        ArrayList<String> responses = new ArrayList<>(randomResponses.values());
        while(current == lastRandomResponse){
            current = responses.get(randomGenerator.nextInt(responses.size()));
        }
        lastRandomResponse = current;
        return current;
    }
     /**
     * Takes an array of keywords and turns them into an ArrayList
     * 
     * @param      keywords
     * @return     an arrayList of the keywords
     */
    private ArrayList<String> createList(String[] keywords){ //i think that i overcomplicated it but it works
        ArrayList<String> key = new ArrayList<>();
        for(String keyword : keywords){
            key.add(keyword);
        }
        return key;
    }
}

