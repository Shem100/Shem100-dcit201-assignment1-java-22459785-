// NAME: AGYEKUM MICHEAL SHEM
// STUDENT ID: 22459785
// QUESTION:3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() { return "Intern"; }
}
