import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.List;

public class EmergencyRoom {
    // Data members
    private PriorityQueue<Patient> triageQueue;
    private ArrayList<MedicalRecord> medicalRecords;
    private LinkedList<Patient> treatmentRoomQueue;
    private Queue<Prescription> prescriptionQueue;
    private Stack<String> operationHistory;
    private ArrayList<Patient> patientDB;
    // Constructor
    public EmergencyRoom(){
        triageQueue = new PriorityQueue<>();
        medicalRecords = new ArrayList<>();
        treatmentRoomQueue = new LinkedList<>();
        prescriptionQueue = new LinkedList<>();
        operationHistory = new Stack<>();
        patientDB = new ArrayList<>();
    }
    /*
     * Modifier method to admit a patient to the ER
     * @param p Patient to be admitted
     * Time complexity: O(n)
     */
    public void admitPatient(Patient p){
        triageQueue.add(p);
        boolean inserted = false;
        for(int i = 0; i < patientDB.size(); i++){
            if(p.compareTo(patientDB.get(i)) < 0){
                patientDB.add(i, p);
                inserted = true;
                break;
            }
        }
        if(!inserted){
            patientDB.add(p);
        }
        // match reference output exactly (lowercase "emergency room", no trailing period)
        System.out.println("Patient " + p.getPatientId() + " admitted to the emergency room");
        operationHistory.push("ER operation --> Admit Patient:" + p.getPatientId());
    }
    /*
     * Modifier method to treat the next patient in the triage queue
     * @return Patient being treated
     * Time complexity: O(log n)
     */
    public Patient treatNextPatient(){
        Patient nextPatient = triageQueue.poll();
        if(nextPatient != null){
            treatmentRoomQueue.add(nextPatient);
            // use same wording as reference
            operationHistory.push("ER operation --> Treat Patient:" + nextPatient.getPatientId());
        }
        return nextPatient;
    }
    /*
     * Modifier method to complete treatment for a patient
     * @param patientID ID of the patient whose treatment is to be completed
     * Time complexity: O(n)
     */
    public void completePatientTreatment(String patientID){
        for(int i = 0; i < treatmentRoomQueue.size(); i++){
            if(treatmentRoomQueue.get(i).getPatientId().equals(patientID)){
                Patient p = treatmentRoomQueue.remove(i);
                p.setTreated(true);
                // match reference wording
                operationHistory.push("ER operation --> Patient treated:" + patientID);
                // match reference formatting (no trailing period)
                System.out.println("Patient " + patientID + " treatment completed");
                break;
            }
        }
    }
    /*
     * Modifier method to add a medical record
     * @param mr MedicalRecord to be added
     * Time complexity: O(1)
     */
    public void addMedicalRecord(MedicalRecord mr){
        medicalRecords.add(mr);
        operationHistory.push("ER operation --> Medical Record added:" + mr.getID());
        // match reference formatting (no trailing period)
        System.out.println("Medical Record " + mr.getID() + " added");
    }
    /*
     * Modifier method to issue a prescription
     * @param p Prescription to be issued
     * Time complexity: O(1)
     */
    public void issuePrescription(Prescription p){
        prescriptionQueue.add(p);
        // history and message should use the prescription ID
        operationHistory.push("ER operation --> Prescription issued:" + p.getID());
        // match reference formatting (no trailing period)
        System.out.println("Prescription " + p.getID() + " issued");
    }
    /*
     * Modifier method to fill the next prescription
     * @return Prescription being filled
     * Time complexity: O(1)
     */
    public Prescription fillNextPrescription(){
        Prescription nextPrescription = prescriptionQueue.poll();
        if(nextPrescription != null){
            operationHistory.push("ER operation --> Prescription filled:" + nextPrescription.getID());
            // match reference formatting (no trailing period)
            System.out.println("Prescription " + nextPrescription.getID() + " filled");
        }
        return nextPrescription;
    }
    /*
     * Accessor methods
     * Time complexity: O(n)
     */
    public List<Patient> getTriageWaitingList(){
        // Return patients in priority order (highest priority first)
        ArrayList<Patient> list = new ArrayList<>();
        PriorityQueue<Patient> copy = new PriorityQueue<>(triageQueue);
        while(!copy.isEmpty()){
            list.add(copy.poll());
        }
        return list;
    }
    public List<Patient> getPatientsInTreatment(){
        return new ArrayList<>(treatmentRoomQueue);
    }
    public int getPendingPrescriptionsCount(){
        return prescriptionQueue.size();
    }
    /*
     * Modifier method to undo the last operation
     * @return true if an operation was undone, false otherwise
     * Time complexity: O(1)
     */
    public boolean undoLastOperation(){
        if(!operationHistory.isEmpty()){
            String lastOperation = operationHistory.pop();
            System.out.println("Undoing ER operation --> " + lastOperation);
            return true;
        }
        return false;
    }
    /*
     * Accessor method to get the history of operations
     * @return List of operation history strings
     * Time complexity: O(n)
     */
    public List<String> getOperationHistory(){
        // return history with most recent operation first (matches reference)
        ArrayList<String> list = new ArrayList<>();
        for(int i = operationHistory.size() - 1; i >= 0; i--){
            list.add(operationHistory.get(i));
        }
        return list;
    }
    /*
     * Accessor method for statistics
     * Time complexity: O(n)
     */
    public List<Pair<String,Double>>getAverageWaitingTimeBySeverity(){
        double c_agg=0.0,u_agg=0.0,s_agg=0.0,n_agg=0.0;
        int c_count=0,u_count=0,s_count=0,n_count=0;
        for(Patient p:patientDB){
            switch(p.getSeverity()){
                case "CRITICAL":
                    c_agg += p.getWaitingTime();
                    c_count++;
                    break;
                case "URGENT":
                    u_agg += p.getWaitingTime();
                    u_count++;
                    break;
                case "STANDARD":
                    s_agg += p.getWaitingTime();
                    s_count++;
                    break;
                case "NON_URGENT":
                    n_agg += p.getWaitingTime();
                    n_count++;
                    break;
            }
        }
        ArrayList<Pair<String,Double>> avgList = new ArrayList<>();
        if(c_count>0){
            avgList.add(new Pair<>("CRITICAL",c_agg/c_count));
        }
        if(u_count>0){
            avgList.add(new Pair<>("URGENT",u_agg/u_count));
        }
        if(s_count>0){
            avgList.add(new Pair<>("STANDARD",s_agg/s_count));
        }
        if(n_count>0){
            avgList.add(new Pair<>("NON_URGENT",n_agg/n_count));
        }
        return avgList;
    }
    /*
     * Accessor method to get patient count by severity
     * @return List of pairs with severity and corresponding patient count
     * Time complexity: O(n)
     */
    public List<Pair<String,Integer>> getPatientCountBySeverity(){
        int c_count=0,u_count=0,s_count=0,n_count=0;
        for(Patient p:patientDB){
            switch(p.getSeverity()){
                case "CRITICAL":
                    c_count++;
                    break;
                case "URGENT":
                    u_count++;
                    break;
                case "STANDARD":
                    s_count++;
                    break;
                case "NON_URGENT":
                    n_count++;
                    break;
            }
        }
        ArrayList<Pair<String,Integer>> countList = new ArrayList<>();
        countList.add(new Pair<>("CRITICAL",c_count));
        countList.add(new Pair<>("URGENT",u_count));
        countList.add(new Pair<>("STANDARD",s_count));
        countList.add(new Pair<>("NON_URGENT",n_count));
        return countList;
    }
    /*
     * Accessor method to get treatment room utilization
     * @param rooms Number of treatment rooms
     * @return Utilization ratio (0.0 to 1.0)
     * Time complexity: O(1)
     */
    public double getTreatmentRoomUtilization(int rooms){
        if(rooms <= 0) return 0.0;
        double raw = (double)treatmentRoomQueue.size() / rooms;
        if(raw > 1.0) return 1.0;
        return raw;
    }


}
