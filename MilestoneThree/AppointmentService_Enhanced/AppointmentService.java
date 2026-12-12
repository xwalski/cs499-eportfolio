import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AppointmentService {
    private List<Appointment> appointmentList = new ArrayList<Appointment>();

    public Appointment findAppointment(String appointmentID) {
        Appointment tempAppointment = null;

        for (int i = 0; i < appointmentList.size(); i++) {
            if (appointmentID == appointmentList.get(i).getID()) {
                tempAppointment = appointmentList.get(i);
            }
        }

        return tempAppointment;
    }

    public void addAppointment(String appointmentID) {
        Appointment tempAppointment = findAppointment(appointmentID);
        if (tempAppointment == null) {
            appointmentList.add(new Appointment(appointmentID));
        }
        else {
            throw new IllegalArgumentException("Appointment already exists in list");
        }
    }

    public void deleteAppointment(String appointmentID) {
        int tempIndex = -1;
        for (int i = 0; i < appointmentList.size(); i++) {
            if (appointmentID == appointmentList.get(i).getID()) {
                tempIndex = i;
            }
        }

        if(tempIndex == -1) {
            throw new IllegalArgumentException("Appointment does not exist in list");
        }
        else {
            appointmentList.remove(tempIndex);
        }

    }

    public Integer getLength() {
        return this.appointmentList.size();
    }

    public void searchAppointments(String appointmentID) {
        Appointment tempAppointment = findAppointment(appointmentID);
        if (tempAppointment != null) {
            this.findAppointment(appointmentID).displayInfo();
        }
        else {
            throw new IllegalArgumentException("Appointment doesn't exist in list");
        }
    }

    public void displayAppointments() {
        System.out.println("-----Appointments-----");
        for (int i = 0; i < appointmentList.size(); i++) {
            appointmentList.get(i).displayInfo();
        }
    }

    public void changeAppointmentDate(String appointmentID, Date newDate) {
        int tempIndex = -1;
        for (int i = 0; i < appointmentList.size(); i++) {
            if (appointmentID == appointmentList.get(i).getID()) {
                tempIndex = i;
            }
        }

        if(tempIndex == -1) {
            throw new IllegalArgumentException("Appointment does not exist in list");
        }
        else {
            appointmentList.get(tempIndex).setDate(newDate);
        }
    }

    public void changeAppointmentDescription(String appointmentID, String newDescription) {
        int tempIndex = -1;
        for (int i = 0; i < appointmentList.size(); i++) {
            if (appointmentID == appointmentList.get(i).getID()) {
                tempIndex = i;
            }
        }

        if(tempIndex == -1) {
            throw new IllegalArgumentException("Appointment does not exist in list");
        }
        else {
            appointmentList.get(tempIndex).setDescription(newDescription);
        }
    }
}
