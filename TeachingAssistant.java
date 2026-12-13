import java.util.ArrayList;

public class TeachingAssistant extends Student {
    private String assignedCourse;
    private ArrayList<String> enrolledCourses = new ArrayList<>();
    private int units = 0;
    private double tuitionBalance = 0.0;
    private double monthlyStipend = 18000.0;
    
    // ***** Parametarized Constructor *****
    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }
    
    //getter and setter
    public String getAssignedCourse(){
        return assignedCourse;
    }
    
    public void setAssignedCourse(String assignedCourse){
        this.assignedCourse = assignedCourse;
    }
    
    public ArrayList<String> getEnrolledCourses(){
        return enrolledCourses;
    }

    public void setEnrolledCourses(ArrayList<String>enrolledCourses){
        this.enrolledCourses = enrolledCourses;
    }
    
    public int getUnits(){
        return units;
    }
    
    public void setUnits(int units){
        this.units = units;
    }
    
    public double getTuitionBalance(){
        return tuitionBalance;
    }
    
    public void setTuitionBalance(double tuitionBalance){
        this.tuitionBalance = tuitionBalance;
    }
    
    public double getMonthlyStipend(){
        return monthlyStipend;
    }
    
    public void setMonthlyStipend(double monthlyStipend){
        this.monthlyStipend = monthlyStipend;
    }
    
    //methods
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + fullName + " assigned to assist " + getAssignedCourse());
    }

    @Override
    public void enrollCourse(String courseCode, int u) {
        getEnrolledCourses().add(courseCode + " (" + u + "u)");
        units += u;
        System.out.println("[ENROLL] TA " + fullName + " enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        getEnrolledCourses().removeIf(c -> c.startsWith(courseCode));
        System.out.println("[DROP] TA dropped " + courseCode);
    }

    @Override
    public double calculateTuitionOrStipend() {
        double grossTuition = (units * 2800.0) + 6000.0;
        tuitionBalance = grossTuition - monthlyStipend;
        return tuitionBalance;
    }

    @Override
    public void processPayment(double amount) {
        tuitionBalance -= amount;
        System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + tuitionBalance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        monthlyStipend += (monthlyStipend * percentage);
        if(percentage >= 0){
            this.monthlyStipend = percentage;
            System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + fullName);
        }else{
            System.out.println("Error!");
        }
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + fullName + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + getEnrolledCourses() + " | Net Ledger: PHP " + getTuitionBalance());
    }

    @Override
    public void approveClearance() {
        if (tuitionBalance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] TA " + fullName + " cleared.");
        } else {
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + tuitionBalance);
        }
    }
    
    @Override // new method from main
    public String getDetails(){
        return ": [TA] " + id + " - " + fullName + " (Assisting: " + getAssignedCourse() + ")";
    }
}
