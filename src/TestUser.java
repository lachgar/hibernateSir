
import entities.Client;
import entities.Employe;
import entities.User;
import services.ClientService;
import services.EmployeService;
import services.UserService;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author X1 YOGA
 */
public class TestUser {
    public static void main(String[] args) {
        EmployeService es = new EmployeService();
        ClientService  cs = new ClientService();
        UserService us = new UserService();
        
        es.create(new Employe("123332", "email@com.cc", "1111"));
        cs.create(new Client("Rami", "Amine", "rami@gmail.com", "qwerty"));
           
        for(User u : us.findAll())
            System.out.println(u.getClass().getSimpleName());
    }
}
