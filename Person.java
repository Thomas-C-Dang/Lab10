
/**
 * The simplest class ever if you are thinking about any type of person. The Person class gives methods of how a person can be named.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 12/1/2025
 */
public class Person
{
    // instance variables - replace the example below with your own
    private String name;
    public static final int CURRENT_YEAR = 2025;
    /**
     * Constructor for Person objects, without knowing the name
     */
    public Person()
    {
        name = "No name yet";
    }
    /**
     * Constructor for Person objects, with a pre entered name
     * @param String name
     */
    public Person(String toName)
    {
        name = toName;
    }
    /**
     * Changes a Person object's name value.
     * @param String new name
     */
    public void setName(String newName){
        name = newName;
    }
    /**
     * Gets a person's name in order to pass it into methods or other types of code.
     * @return String name
     */
    public String getName(){
        return name;
    }
    /**
     * Returns details about a person, specifically their name in a printed statement
     * @return String printed name
     */
    public String toString(){
        return "Name: " + name;
    }
}