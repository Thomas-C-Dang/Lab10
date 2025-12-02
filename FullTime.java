
/**
 * Extended from the Employee class, this class provides details about a FULL TIME employee
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 12/1/2025
 */
public class FullTime extends Employee
{
    // instance variables - replace the example below with your own
    private double salary;

    /**
     * Constructor for Fulltime Objects, which is most of the data is Employee and Person constructors before the salary is set to 0.
     */
    public FullTime(){
        super();
        salary = 0;
    }
    /**
     * Constructor for Fulltime Objects, which is most of the data is Employee and Person constructors before the salary is set by a provided number
     * @param String name, int year hired, String ID Number, double salary
     */
    public FullTime(String inName, int inHireYear, String inIdNum, double salary)
    {
        super(inName, inHireYear, inIdNum);
        this.salary = salary;
    }

    /**
     *  Sets a new salary with an updated one in a Full Time Employee's record
     *  @param double new salary 
     */
    public void setSalary(double newSalary)
    {
        salary = newSalary;
    }
    /**
     * Provides a full time employee's salary for methods or blocks of code
     * @return salary
     */
    public double getSalary()
    {
        return salary;
    }
    /**
     * Provides and prints out details of a full time employee, such as their salary.
     * @return String details about a full time employee
     */
    public String toString(){
        return super.toString() + "\nSalary: $" + String.format("%,.2f", getSalary());
    }
}