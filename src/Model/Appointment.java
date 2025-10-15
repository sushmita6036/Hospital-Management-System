package Model;

public class Appointment {
    private int appId;
    private int patientId;
    private int doctorId;
    private String date;
    private String time;
    

   

    public Appointment(int appId, int patientId, int doctorId, String date, String time) {
        this.appId = appId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        
    }

    public int getAppId() {
        return appId;
    }

    public void setAppId(int appId) {
        this.appId = appId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
    
    @Override
    public String toString() {
        return "Appointment [appId=" + appId + ", patientId=" + patientId + ", doctorId=" + doctorId + 
               ", date=" + date + ", time=" + time + "]";
    }
}
