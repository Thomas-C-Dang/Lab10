
/**
 * Extended from the Person class, it provides methods about an employee of a company, such as the hiring year or ID number.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 12/1/2025
 */
public class Employee extends Person
{
    // instance variables - replace the example below with your own
    private int hireYear;
    private String idNum;

    /**
     * Constructor for Employee objects. Calls the Person class' default constructor if there's nothing provided.
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding...";
    }
    /**
     * Constructor for Employee objects if data is provided. Puts the name value into the Person class before adding in the hired year and ID number to make an Employee object, classified as a person
     */
    public Employee(String name, int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }
    /**
     * Compares two employees to see if they are the same one, based on their ID number.
     * @return boolean if they are the same person
     */
    public boolean equals (Object o){
        boolean isEqual = false;
        if (o != null && getClass()==o.getClass()){
            Employee copy = (Employee)o;
        if (idNum.equalsIgnoreCase(copy.idNum))
            isEqual = true;
        }
        return isEqual;
    }
    /**
     * Calculates the service years based on the current year minus the hired year
     * @return int years served
     */
    public int getServiceYears(){
        return CURRENT_YEAR - hireYear;
    }
    /**
     * Updates the year hired for an employee
     * @param int new year hired
     */
    public void setHireYear(int hireYear){
        this.hireYear = hireYear;
    }
    /**
     * Updates the ID number for an employee
     * @param String new ID number
     */
    public void setIdNum(String idNum){
        this.idNum = idNum;
    }
    /**
     * Takes an employee's hired year for other methods or blocks of code
     * @return int employee's hired year
     */
    public int getHireYear(){
        return hireYear;
    }
    /**
     * Takes an employee's ID number for other methods or blocks of code
     * @return String ID Number
     */
    public String getIdNum(){
        return idNum;
    }
    /**
     * Gives details about a specific employee, such as their name, ID, and more.
     * @return String short summary about an employee
     */
    public String toString(){
        return super.toString() + "\nID Number: " + getIdNum() + "\nYear Hired: "    
            + getHireYear() + " Years of Service: " + getServiceYears();
    }
}