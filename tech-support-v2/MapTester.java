import java.util.HashMap;
/**
 * Décrivez votre classe MapTester ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class MapTester
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private HashMap<String,String> phonebook;

    /**
     * Constructeur d'objets de classe MapTester
     */
    public MapTester()
    {
        // initialisation des variables d'instance
        phonebook = new HashMap<>();
    }

    /**
     * Un exemple de méthode - remplacez ce commentaire par le vôtre
     *
     * @param  y   le paramètre de la méthode
     * @return     la somme de x et de y
     */
    public void enterNumber(String name, String number) //27
    {
        // Insérez votre code ici
        phonebook.put(name,number);
    }
    public String lookUpNumber(String name){
        return phonebook.get(name);
    }
}