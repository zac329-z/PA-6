import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Prescription {
    // Data members
    private String id;
    private String patientID;
    private String patientName;
    private String medication;
    private String dosage;
    private LocalDateTime issuedTime;
    private boolean filled;
    // Constructor
    public Prescription(String i,String pi,String n,String m, String d){
        id = i;
        patientID = pi;
        patientName = n;
        medication = m;
        dosage = d;
        issuedTime = LocalDateTime.now();
        filled = false;
    }
    // Accessor methods
    public String getID(){return id;}
    public String getPatientId(){return patientID;}
    public String getPatientName(){return patientName;}
    public String getMedication(){return medication;}
    public String getDosage(){return dosage;}
    public LocalDateTime getIssuedTime(){return issuedTime;}
    public boolean isFilled(){return filled;}
    // Modifier methods
    public void setID(String i){id = i;}
    public void setPatientID(String pi){patientID = pi;}
    public void setPatientName(String n){patientName = n;}
    public void setMedication(String m){medication = m;}
    public void setDosage(String d){dosage = d;}
    public void setIssuedTime(LocalDateTime it){issuedTime = it;}
    public void setFilled(boolean f){filled = f;}
    /*
     * toString method to get a formatted string representation of the prescription
     * @return formatted string with prescription details
     */
    public String toString(){
        DateTimeFormatter form = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String issTime = issuedTime.format(form);
        return String.format("%3s\t%s\t%s\t%s\t%s\t%s\t%b",
                id, patientID, patientName, medication, dosage, issTime, filled);
    }
    

}
