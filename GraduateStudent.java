public class GraduateStudent extends Student {
    private String thesisTopic;
    private double researchGrant = 0.0;
    private static final int graduate_course_units = 3;

    // ***** Parametarized Constructor *****
    // 3-argument constructor (called by UniversityLegacySystem)
    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
    }

    // 4-argument constructor
    public GraduateStudent(String id, String fullName, String thesisTopic, double researchGrant) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
        this.researchGrant = researchGrant;
    }

    //getter and setter
    public String getThesisTopic() { 
        return thesisTopic; 
    }
    
    public void setThesisTopic(String thesisTopic){
        this.thesisTopic = thesisTopic;
    }
    
    public double getResearchGrant() {
        return researchGrant; 
    }
    
    public void setResearchGrant(double researchGrant){
        this.researchGrant = researchGrant;
    }
    
    public String getGrantOrDiscountPrompt() {
        return "Enter flat research grant in PHP: ";
    }

    protected int readUnitstoDrop() {
        return graduate_course_units;
    }
    
    //methods
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + fullName + " (" + id + ") | Thesis: " + thesisTopic);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (totalUnits + units > 12) {
            System.out.println("[ERROR] Grad max unit load (12) exceeded for " + fullName);
            return;
        }
        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Added grad course " + courseCode + " to " + fullName);
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {
                courses.remove(i);
                totalUnits -= readUnitstoDrop();
                System.out.println("[DROP] Dropped grad course " + courseCode);
                return;
            }
        }
    }

    @Override
    public double calculateTuitionOrStipend() {
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (totalUnits * ratePerUnit) + labAndLibraryFee;
        balance = gross - researchGrant;
        if (balance < 0) balance = 0;
        return balance;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        balance -= amount;
        System.out.println("[BILLING] Grad payment of PHP " + amount + " received. Remaining: PHP " + balance);
    }
    
    @Override
    public void applyScholarshipOrGrant(double flatAmount) {
        if(flatAmount >= 0){
            this.researchGrant = flatAmount;
            System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + fullName);   
        }else{
            System.out.println("Error!");
        }
    }
    

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] Grad student " + fullName + " is CLEARED.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: Balance remaining PHP " + balance);
        }
    }

    @Override // new method from main
    public String getDetails(){
        return ": [GRAD] " + id + " - " + fullName + " (Thesis: " + getThesisTopic() + ")";
    }
}
