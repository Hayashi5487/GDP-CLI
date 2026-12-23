/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cli.gdp;

import java.time.LocalDate;

/*
 * @author hayas
 */
public class Depense {
    private double montant;
    private String categorie;
    private String description;
    private LocalDate date;
    
    public Depense(double montant, String categorie, String description) {
        this.montant = montant;
        this.categorie = categorie;
        this.description = description;
        this.date = LocalDate.now();
    }
    
    public Depense(double montant, String categorie, String description, LocalDate date) {
        this.montant = montant;
        this.categorie = categorie;
        this.description = description;
        this.date = date;
    }
    
    public double getMontant() {
        return montant;
    }
    
    public String getCategorie() {
        return categorie;
    }
    
    public String getDescription() {
        return description;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %.2f euros | %s | %s", date, montant, categorie, description);
    }
}
