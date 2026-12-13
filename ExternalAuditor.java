import java.util.ArrayList;

public class ExternalAuditor extends Student {
    private String organization;
    private ArrayList<String> auditedCourses = new ArrayList<>();
    private double flatFeeBalance = 0.0;
    
    // ***** Parametarized Constructor *****
    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }
    
    //getter and setter
    public String getOrganization(){
        return organization;
    }
    
    public void setOrganization(String organization){
        this.organization = organization;
    }
    
    public ArrayList<String> getAuditedCourses(){
        return auditedCourses;
    }
    
    public void setAuditedCourses(ArrayList<String> auditedCourses){
        this.auditedCourses = auditedCourses;
    }
    
    public double getFlatFeeBalance(){
        return flatFeeBalance;
    }
    
    public void setFlatFeeBalance(double flatFeeBalance){
        this.flatFeeBalance = flatFeeBalance;
    }
    
    //methods
    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + fullName + " from " + organization);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        auditedCourses.add(courseCode + " [AUDIT]");
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
    }

    @Override
    public void dropCourse(String courseCode) {
        auditedCourses.removeIf(c -> c.startsWith(courseCode));
        System.out.println("[AUDIT] Removed " + courseCode);
    }

    @Override
    public double calculateTuitionOrStipend() {
        flatFeeBalance = auditedCourses.size() * 2000.0;
        return flatFeeBalance;
    }

    @Override
    public void processPayment(double amount) {
        flatFeeBalance -= amount;
        System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + flatFeeBalance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        flatFeeBalance -= (flatFeeBalance * percentage);
        if(percentage >= 0){
            this.flatFeeBalance = percentage;
            System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + fullName);
        }else{
            System.out.println("Error!");
        }
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + fullName + " ===");
        System.out.println("Audited Courses: " + auditedCourses);
    }

    @Override
    public void approveClearance() {
        System.out.println("[CLEARANCE] Library/Campus pass " + (flatFeeBalance <= 0 ? "ACTIVE" : "SUSPENDED"));
    }

    @Override //new method from main
    public String getDetails(){
        return ": [AUDITOR] " + id + " - " + fullName + " (" + getOrganization() + ")";
    }
}
