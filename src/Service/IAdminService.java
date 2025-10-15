package Service;

import java.util.List;

import Model.Admin;

public interface IAdminService {
	boolean addAdmin(Admin admin);
    List<Admin> getAllAdmins();
    boolean deleteAdmin(int adminId);
}
