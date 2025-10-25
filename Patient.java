import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.time.Duration;

public class Patient implements Comparable<Patient>{
    // Data members
    private static String[] severities = {"CRITICAL","URGENT","STANDARD","NON_URGENT"};
    private String id;
    private String name;
    private int age;
    private String severity;
    private String symptoms;
    private LocalDateTime arrivalTime;
    private boolean treated;
    // Default constructor
    public Patient(String id,String name,int age,String severity,String symptoms){
        this.id = id;
        this.name = name;
        this.age = age;
        this.severity = severity;
        this.symptoms = symptoms;
        arrivalTime = LocalDateTime.now();
        treated = false;
    }
    // Accessor methods
    public String getPatientId(){return id;}
    public String getName(){return name;}
    public int getAge(){return age;}
    public String getSeverity(){return severity;}
    public String getSymptoms(){return symptoms;}
    public LocalDateTime getArrivalTime(){return arrivalTime;}
    public boolean getTreated(){return treated;}
    // Modifier methods
    public void setID(String i){id = i;}
    public void setName(String n){name = n;}
    public void setAge(int a){age = a;}
    public void setSeverity(String s){severity = s;}
    public void setSymptoms(String s){symptoms = s;}
    public void setArrivalTime(LocalDateTime a){arrivalTime = a;}
    public void setTreated(boolean t){treated = t;}
    /*
     * Comparator method to compare patients based on severity and arrival time
     * @return negative int if this patient has higher priority, positive if lower, zero if equal
     */
    public int compareTo(Patient p){
        HashMap<String,Integer> priority = new HashMap<>();
        for(int i = 0; i < severities.length; i++){
            priority.put(severities[i], i);
        }
        Integer a = priority.get(this.severity);
        Integer b = priority.get(p.getSeverity());
        // if severity is unknown, treat it as lowest priority
        if(a == null) a = severities.length;
        if(b == null) b = severities.length;
        if(a.equals(b)){
            return this.arrivalTime.compareTo(p.getArrivalTime());
        }
        return a - b;
    }
    /*
     * Equals method to check if two patients are the same based on ID
     * @return true if IDs are equal, false otherwise
     */
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Patient)) return false;
        Patient p = (Patient)o;
        return id.equals(p.getPatientId());
    }
    /*
     * toString method to get a formatted string representation of the patient
     * @return formatted string with patient details
     */
    public String toString(){
        DateTimeFormatter form = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String patTime = arrivalTime.format(form);
        return String.format("%s\t%s\t%2d\t%s",id,name,age,patTime);
    }
    /*
     * Accessor method to get waiting time in seconds
     * @return waiting time in seconds
     */
    public long getWaitingTime(){
        Duration duration = Duration.between(arrivalTime, LocalDateTime.now());
        return duration.toSeconds();
    }

}
