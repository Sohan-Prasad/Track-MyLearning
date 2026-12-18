package hierarchicalInheritance;

import javax.print.Doc;

public class HierarchicalInheritance {
    public void HierarchicalInheritanceAction()
    {
        HospitalStaff doctor = new Doctor();
        doctor.login();
        HospitalStaff nurse = new Nurse();
        nurse.login();
        HospitalStaff reception = new Receptionist();
        reception.login();

    }
}
