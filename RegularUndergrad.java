public class RegularUndergrad extends Student {
    private String program;
    private double discountRate = 0.0;
    private static final int undergrad_course_units = 3;
    
    // ***** Parametarized Constructor *****
    // 3-argument constructor (called by UniversityLegacySystem)
    public RegularUndergrad(String id, String fullName, String program) {//constructor overloading
        super(id, fullName);
        this.program = program;
    }

    // 4-argument constructor
    public RegularUndergrad(String id, String fullName, String program, double discountRate) {
        super(id, fullName);
        this.program = program;
        this.discountRate = discountRate;
    }
    
    //getter and setter
    public String getProgram() { 
        return program; 
    }
    
    public void setProgram(String program){
        this.program = program;
    }
    
    public double getDiscountRate() { 
        return discountRate; }
        
    public void setDiscountRate(double discountRate){
            this.discountRate = discountRate;
    }
    
    public String getGrantOrDiscountPrompt() {
        return "Enter discount rate (e.g., 0.20 for 20%): "; //Polymorphic prompt: eliminates instanceof checks and inconsistent parameter assumptions in Main
    } 
    
    protected int readUnitstoDrop() { //created to read value for the actual unit of the subject to drop
        return undergrad_course_units;
    }
    
    //methods
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + fullName + " (" + id + ") registered under " + program);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (totalUnits + units > 24) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + fullName);
            return;
        }
        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
    }
    
    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {
                courses.remove(i);
                totalUnits -= readUnitstoDrop();
                System.out.println("[DROP] Dropped " + courseCode + " for " + fullName);
                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (totalUnits * ratePerUnit) + miscFee;
        balance = gross - (gross * discountRate);
        return balance;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        balance -= amount;
        System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + balance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) { 
        if(percentage >= 0){
            this.discountRate = percentage;
            System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + fullName);
        }else{
            System.out.println("Error!");
        }
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Program: " + program + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] " + fullName + " is CLEARED for exams.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: " + fullName + " still owes PHP " + balance);
        }
    }
    
    @Override //new method from main
    public String getDetails(){
        return ": [UNDERGRAD] " + id + " - " + fullName + " (" + getProgram() + ")";
    }
}