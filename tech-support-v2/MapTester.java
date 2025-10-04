import java.util.HashMap;
/**
 * Creates a phone book with names and phone numbers
 *
 * @author Madeleine Siwick
 * @version (un numéro de version ou une date)
 */
public class MapTester
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private HashMap<String,String> phonebook;

    /**
     * Constructor of MapTester objects
     */
    public MapTester()
    {
        // initialisation des variables d'instance
        phonebook = new HashMap<>();
    }

    /**
     * enter a name and number pair
     * 
     * @param      name
     * @param      number
     */
    public void enterNumber(String name, String number) //27
    {
        // Insérez votre code ici
        phonebook.put(name,number);
    }
    /**
     * finds the number associated with a certain name
     * 
     * @param      name
     * @return     the associated number
     */
    public String lookUpNumber(String name){
        return phonebook.get(name);
    }
}