package Service;

import java.util.List;
import Model.Appointment;

public interface IAppointmentService {
	boolean bookAppointment(Appointment appointment);
    List<Appointment> getAllAppointments();
    boolean updateAppointment(Appointment appointment);
    boolean cancelAppointment(int appointmentId);
}
