import java.util.Date;

public class Appointment {
    private String appointmentID;
    private Date appointmentDate;
    private String description;

    public Appointment(String appointmentID) {
        this.setID(appointmentID);
        this.appointmentDate = new Date();
        this.description = "default";
    }

    private void setID(String appointmentID) {
        if (appointmentID == null) {
            throw new IllegalArgumentException("Appointment ID cannot be null");
        }
        else if(appointmentID.length() > 10) {
            throw new IllegalArgumentException("Appointment ID too long");
        }
        else {
            this.appointmentID = appointmentID;
        }
    }

    public String getID() {
        return this.appointmentID;
    }

    public void setDate(Date inputDate) {
        if (inputDate == null) {
            throw new IllegalArgumentException("Appointment Date cannot be null");
        }
        else if(inputDate.before(new Date())) {
            throw new IllegalArgumentException("Appointment Date cannot be in the past");
        }
        else {
            this.appointmentDate = inputDate;
        }
    }

    public Date getDate() {
        return this.appointmentDate;
    }

    public void setDescription(String desc) {
        if (desc == null) {
            throw new IllegalArgumentException("Appointment description cannot be null");
        }
        else if(desc.length() > 50) {
            throw new IllegalArgumentException("Appointment description too long");
        }
        else {
            this.appointmentID = desc;
        }
    }

    public String getDescription() {
        return this.description;
    }

    public void displayInfo() {
        System.out.printf("%s, %tD, %s %n", this.appointmentID, this.appointmentDate, this.description);
    }

}

