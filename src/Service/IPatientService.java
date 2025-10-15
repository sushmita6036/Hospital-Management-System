package Service;

import java.util.List;
import Model.Patient;

public interface IPatientService {
	boolean addPatient(Patient patient);
    List<Patient> getAllPatients();
    boolean updatePatient(Patient patient);
    boolean deletePatient(int patientId);
}
