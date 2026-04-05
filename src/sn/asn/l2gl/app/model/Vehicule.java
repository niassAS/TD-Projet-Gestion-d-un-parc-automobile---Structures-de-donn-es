package sn.asn.l2gl.app.model;

public class Vehicule extends Entite {
    private final String immatriculation;
    private final String marque;
    private int kilometrage;
    private EtatVehicule etat;
    private final int annee;

    public Vehicule(Long id, String immatriculation, String marque, int kilometrage, EtatVehicule etat, int annee) {
        super(id);

        if (immatriculation == null || immatriculation.isEmpty()) {
            throw new IllegalArgumentException("Immatriculation invalide");
        }
        if (marque == null || marque.isEmpty()) {
            throw new IllegalArgumentException("Marque invalide");
        }
        if (kilometrage < 0) {
            throw new IllegalArgumentException("Kilométrage invalide");
        }
        if (annee < 1990) {
            throw new IllegalArgumentException("Année invalide");
        }

        this.immatriculation = immatriculation;
        this.marque = marque;
        this.kilometrage = kilometrage;
        this.etat = etat;
        this.annee = annee;
    }

    public String getImmatriculation() {
        return immatriculation;
    }
    public String getMarque() {
        return marque;
    }
    public int getKilometrage() {
        return kilometrage;
    }
    public EtatVehicule getEtat() {
        return etat;
    }
    public int getAnnee() {
        return annee;
    }

    public void setKilometrage(int km) {
        if (km < 0) {
            throw new IllegalArgumentException("km invalide, doit etre positif (km > 0)");
        }
        this.kilometrage = km;
    }

    public void setEtat(EtatVehicule e) {
        if (e == null){
            throw new IllegalArgumentException("etat null");
        }
        this.etat = e;
    }

    @Override
    public String afficher() {
        return "Vehicule{id=" + getId() +
                ", immatriculation='" + immatriculation + '\'' +
                ", marque='" + marque + '\'' +
                ", km=" + kilometrage +
                ", etat=" + etat +
                ", annee=" + annee +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicule)) return false;

        Vehicule other = (Vehicule) o;
        return immatriculation.equals(other.immatriculation);
    }

    @Override
    public int hashCode() {
        return immatriculation.hashCode();
    }
}
