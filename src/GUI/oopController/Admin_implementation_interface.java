
package GUI.oopController;

import GUI.oopModel.Admin_oop;
import java.util.ArrayList;
import java.util.List;


public interface Admin_implementation_interface {
    public void Add(Admin_oop admins);
  public void Update(Admin_oop admins);
  public void Delete_by_id(int id);

  public List<Admin_oop> list();
  
    
    
}
