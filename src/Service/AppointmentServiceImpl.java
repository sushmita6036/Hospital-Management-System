package Service;

import dao.AppointmentDAO;
import Model.Appointment;
import java.util.List;

public class AppointmentServiceImpl implements IAppointmentService {

    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    public boolean bookAppointment(Appointment appointment) {
        return appointmentDAO.bookAppointment(appointment);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentDAO.getAllAppointments();
    }

    @Override
    public boolean updateAppointment(Appointment appointment) {
        return appointmentDAO.updateAppointment(appointment);
    }

    @Override
    public boolean cancelAppointment(int appointmentId) {
        return appointmentDAO.cancelAppointment(appointmentId);
    }
}
