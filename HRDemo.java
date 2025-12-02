
/**
 * Demonstrates the Person, Employee, FullTime and Adjunct classes by inheritance.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 12/1/2025
 */
public class HRDemo
{
    public static void main(String[] args){
        FullTime fred = new FullTime("Flintstone, Fred", 2013, "BR-1", 75000.1234);
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);
        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);
        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);
        Person[] staff = new Person[5];
        staff[0] = fred;
        staff[1] = barney;
        staff[2] = wilma;
        staff[3] = betty;
        staff[4] = wilma2;
        for (int i = 1; i <= staff.length; i++){
            System.out.println("Employee" + i);
            System.out.println(staff[i-1].toString() + "\n");
        }
        System.out.println("wilma and wilma2 are the same person?: " + wilma.equals(wilma2) + "\n");
        if (wilma.equals(wilma2)){
            wilma.setName("Slate, Wilma");
        }
        Person[] staff2 = new Person[4];
        staff2[0] = fred;
        staff2[1] = barney;
        staff2[2] = wilma;
        staff2[3] = betty;    
        for (int i = 1; i <= staff2.length; i++){
            System.out.println("Employee" + i);
            System.out.println(staff[i-1].toString() + "\n");
        }        
    }
}