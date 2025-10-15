package Service;

import java.util.List;
import Model.Doctor;

public interface IDoctorService {
	 boolean addDoctor(Doctor doctor);
	    List<Doctor> getAllDoctors();
	    boolean updateDoctor(Doctor doctor);
	    boolean deleteDoctor(int doctorId);
}
