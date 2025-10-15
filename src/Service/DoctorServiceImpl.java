package Service;

import dao.DoctorDAO;
import Model.Doctor;
import java.util.List;

public class DoctorServiceImpl implements IDoctorService {

    private DoctorDAO doctorDAO = new DoctorDAO();

    @Override
    public boolean addDoctor(Doctor doctor) {
        return doctorDAO.addDoctor(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorDAO.getAllDoctors();
    }

    @Override
    public boolean updateDoctor(Doctor doctor) {
        return doctorDAO.updateDoctor(doctor);
    }

    @Override
    public boolean deleteDoctor(int doctorId) {
        return doctorDAO.deleteDoctor(doctorId);
    }
}
