//new abstract class to hold multiple attributes duplicated in multiple classes
import java.util.ArrayList;

abstract class Student implements UniversityEntityOperations {
    protected String id;
    protected String fullName;
    protected ArrayList<String> courses = new ArrayList<>();
    protected int totalUnits = 0;
    protected double balance = 0.0;
    protected boolean cleared = false;
    protected int readUnitstoDrop; //new method (declared as protected)

    // ***** Parametarized Constructor *****
    public Student(String id, String fullName) { //keeps the initialization logic in one place
        this.id = id;
        this.fullName = fullName;
    }
    
    public void setUnitstoDrop(int units) {
        this.readUnitstoDrop = units;
    }
    
    public String getGrantOrDiscountPrompt(){
        return null; //returns null for student types not eligible for grants/discounts
    }
}