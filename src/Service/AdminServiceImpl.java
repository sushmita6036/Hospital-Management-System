package Service;

import dao.AdminDAO;
import Model.Admin;
import java.util.List;

public  class AdminServiceImpl implements IAdminService {

    private AdminDAO adminDAO = new AdminDAO();

    @Override
    public boolean addAdmin(Admin admin) {
        return adminDAO.addAdmin(admin);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminDAO.getAllAdmins();
    }

    @Override
    public boolean deleteAdmin(int adminId) {
        return adminDAO.deleteAdmin(adminId);
    }
}
