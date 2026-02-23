
import entities.Employe;
import entities.Service;
import services.EmployeService;
import services.ServiceService;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author X1 YOGA
 */
public class TestService {
    
    public static void main(String[] args) {
        ServiceService ss = new ServiceService();
        EmployeService es = new EmployeService();
        
        ss.create(new Service("Info"));
        ss.create(new Service("Fin"));
        
        Employe e = es.findById(1);
        e.getServices().add(ss.findById(1));
        e.getServices().add(ss.findById(2));
        es.update(e);
        
        
        
    }
    
}
