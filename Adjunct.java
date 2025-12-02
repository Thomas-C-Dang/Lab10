
/**
 * Extended from the Employee class, it provides exclusive data for an adjunct employee, such as their hours or hourly rate.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 12/1/2025
 */
public class Adjunct extends Employee
{
    // instance variables - replace the example below with your own
    private double hours, hrRate;

    /**
     * Constructor for Adjunct Objects, if there's no hourly rate or hours determined. Puts in default data into the Employee and Person class' constructors.
     */
    public Adjunct(){
        super();
        this.hours = 0;
        this.hrRate = 0;
    }
    /**
     * Constructor for Adjunct objects, which enters the details of a usual Employee, except with hours and hourly rates.
     * @param String name, int year hired, String ID Number, double hours, double hourly rate
     */
    public Adjunct(String inName, int inHireYear, String inIdNum, double hours, double hrRate)
    {
        super(inName, inHireYear, inIdNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }
    /**
     * Takes the hours from an adjunct employee and uses it in methods or blocks of code
     * @return double hours
     */
    public double getHours(){
        return hours;
    }
    /**
     * Takes the hourly rate from an adjunct employee and uses it in methods or blocks of code
     * @return double hourly rate
     */
    public double getHrRate(){
        return hrRate;
    }
    /**
     * Takes both the hours and hourly rate before multiplying it to get the salary of an adjunct employee.
     * @return salary
     */
    public double getSalary()
    {
        return hours * hrRate;
    }
    /**
     * Prints out details of an adjunct employee, such as their hours, hourly rate, and more.
     * @return String summary of an adjunct employee
     */
    public String toString(){
        return super.toString() + "\nHours: " + getHours() +
            " Hourly Rate: $" + getHrRate() + " Salary: $" + String.format("%,.2f", getSalary());
    }
}