
import entities.Produit;
import java.util.Date;
import services.CategorieService;
import services.ProduitService;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author X1 YOGA
 */
public class TestProduit {
    
    public static void main(String[] args) {
        ProduitService ps = new ProduitService();
        CategorieService cs = new CategorieService();
        
        ps.create(new Produit("Lenovo", new Date(), 10000, cs.findById(2)));
        
        
        //for(Produit p : cs.findById(2).getProduits())
          //  System.out.println(p.getNom());
        
        
        for(Produit p : ps.findByCategorie(cs.findById(2)))
            System.out.println(p.getNom());
            
    }
    
}
