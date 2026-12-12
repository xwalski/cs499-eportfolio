import java.util.ArrayList;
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
}
