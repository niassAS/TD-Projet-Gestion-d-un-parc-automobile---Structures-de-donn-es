package sn.asn.l2gl.app.service;

import sn.asn.l2gl.app.model.EtatVehicule;
import sn.asn.l2gl.app.model.Vehicule;
import sn.asn.l2gl.app.model.Entretien;
import java.util.*;
import java.util.stream.Collectors;

//Avec Stockage
// public class ParcAutoService {

//     private final List<Vehicule> vehicules = new ArrayList<>();

//     private final Map<String, Vehicule> indexParImmat = new HashMap<>();

//     public void ajouterVehicule(Vehicule v) {
//         if (v == null) {
//             throw new IllegalArgumentException("vehicule null");
//         }

//         String immat = v.getImmatriculation();

//        if (indexParImmat.containsKey(immat)) {
//            throw new IllegalArgumentException("Immatriculation déjà existante");
//         }

//        vehicules.add(v);
//         indexParImmat.put(immat, v);
//     }

//     public void supprimerVehicule(String immat) {
//         Vehicule v = indexParImmat.get(immat);

//        if (v == null) {
//             throw new IllegalArgumentException("Véhicule introuvable");
//         }

//         vehicules.remove(v);
//        indexParImmat.remove(immat);
//     }

//     public Vehicule rechercher(String immat) {
//         return indexParImmat.get(immat); // O(1)
//     }

//     public List<Vehicule> getVehicules() {
//        return vehicules;
//     }

//    public Set<Vehicule> vehiculesUniques() {
//        return new HashSet<>(vehicules);
        //    }
// }

//Avec Entretien
//public class ParcAutoService {

//    private final List<Vehicule> vehicules = new ArrayList<>();
//    private final Map<String, Vehicule> indexParImmat = new HashMap<>();

//   private final Map<Long, List<Entretien>> entretiensParVehiculeId = new HashMap<>();

//   public void ajouterEntretien(Entretien e) {
//      if (e == null) {
//           throw new IllegalArgumentException("Entretien null");
//       }

//       Long vehId = e.getVehicule().getId();
//       entretiensParVehiculeId
//               .computeIfAbsent(vehId, k -> new ArrayList<>())
        //               .add(e);
//   }

        //   public List<Entretien> getEntretiens(Long vehiculeId) {
        // retourne une liste vide si aucun entretien
        //      return entretiensParVehiculeId.getOrDefault(vehiculeId, Collections.emptyList());
//   }

        //   public void ajouterVehicule(Vehicule v) {
        //  if (v == null) throw new IllegalArgumentException("vehicule null");
//      String immat = v.getImmatriculation();
        //     if (indexParImmat.containsKey(immat)) throw new IllegalArgumentException("Immatriculation déjà existante");

        //       vehicules.add(v);
        //       indexParImmat.put(immat, v);
//  }

//  public void supprimerVehicule(String immat) {
        //     Vehicule v = indexParImmat.get(immat);
//       if (v == null) throw new IllegalArgumentException("Véhicule introuvable");

//     vehicules.remove(v);
//        indexParImmat.remove(immat);
//  }

//   public Vehicule rechercher(String immat) {
//       return indexParImmat.get(immat);
//   }

//   public Set<Vehicule> vehiculesUniques() {
//        return new HashSet<>(vehicules);
//  }

//}

// Avec stream

public class ParcAutoService {

    private final List<Vehicule> vehicules = new ArrayList<>();

    public List<Vehicule> vehiculesDisponibles() {
        return vehicules.stream()
                .filter(v -> v.getEtat() == EtatVehicule.disponible)
                .collect(Collectors.toList());
    }

    public List<String> immatriculationsTriees() {
        return vehicules.stream()
                .map(Vehicule::getImmatriculation)
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Vehicule> top3Kilometrage() {
        return vehicules.stream()
                .sorted(Comparator.comparingInt(Vehicule::getKilometrage).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }

    public void ajouterVehicule(Vehicule v) { vehicules.add(v); }
    public List<Vehicule> getVehicules() { return vehicules; }
}