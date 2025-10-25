import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MedicalRecord {
    // Data members
    private String id;
    private String patientID;
    private LocalDateTime visitDate;
    private String diagnosis;
    private String treatment;
    private String prescribedMedication;
    private String doctorName;
    // Constructor
    public MedicalRecord(String i, String pi, LocalDateTime v, String d, String t, String m, String n){
        id = i;
        patientID = pi;
        visitDate = v;
        diagnosis = d;
        treatment = t;
        prescribedMedication = m;
        doctorName = n;
    }
    // Accessor methods
    public String getID(){return id;}
    public String getPatientID(){return patientID;}
    public LocalDateTime getVisitDate(){return visitDate;}
    public String getDiagnosis(){return diagnosis;}
    public String getTreatment(){return treatment;}
    public String getPrescribedMedication(){return prescribedMedication;}
    public String getDoctorName(){return doctorName;}
    // Modifier methods
    public void setID(String i){id = i;}
    public void setPatientID(String pi){patientID = pi;}
    public void setVisitDate(LocalDateTime v){visitDate = v;}
    public void setDiagnosis(String d){diagnosis = d;}
    public void setTreatment(String t){treatment = t;}
    public void setPrescribedMedication(String m){prescribedMedication = m;}
    public void setDoctorName(String n){doctorName = n;}
    /*
     * toString method to get a formatted string representation of the medical record
     * @return formatted string with medical record details
     */
    public String toString(){
        DateTimeFormatter form = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String visTime = visitDate.format(form);
        return String.format("%s\t%s\t%s\t%s\t%s\t%s\t%s",
                id, patientID, visTime, diagnosis, treatment, prescribedMedication, doctorName);
    }
}
