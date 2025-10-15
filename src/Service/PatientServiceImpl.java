package Service;

import dao.PatientDAO;
import Model.Patient;
import java.util.List;

public class PatientServiceImpl implements IPatientService {

    private PatientDAO patientDAO = new PatientDAO();

    @Override
    public boolean addPatient(Patient patient) {
        return patientDAO.addPatient(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientDAO.getAllPatients();
    }

    @Override
    public boolean updatePatient(Patient patient) {
        return patientDAO.updatePatient(patient);
    }

    @Override
    public boolean deletePatient(int patientId) {
        return patientDAO.deletePatient(patientId);
    }
}
