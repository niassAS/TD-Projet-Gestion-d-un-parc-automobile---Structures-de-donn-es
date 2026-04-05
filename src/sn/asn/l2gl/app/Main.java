package sn.asn.l2gl.app;

import sn.asn.l2gl.app.model.EtatVehicule;
import sn.asn.l2gl.app.model.Vehicule;
import sn.asn.l2gl.app.service.ParcAutoService;
import sn.asn.l2gl.app.model.Entretien;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Vehicule v1 = new Vehicule(1L, "AA-123-AA", "Toyota", 10000, EtatVehicule.disponible, 2020);

        Entretien e1 = new Entretien(1L, v1, LocalDate.now(), "Vidange", 20000);
        Entretien e2 = new Entretien(2L, v1, LocalDate.now(), "Freins", 15000);

        ParcAutoService service = new ParcAutoService();
        service.ajouterVehicule(v1);

        service.ajouterEntretien(e1);
        service.ajouterEntretien(e2);

        List<Entretien> list = service.getEntretiens(v1.getId());
        System.out.println("Nombre d'entretiens pour v1 : " + list.size()); // => 2

    }
}