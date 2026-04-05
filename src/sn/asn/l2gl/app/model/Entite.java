package sn.asn.l2gl.app.model;

public abstract class Entite implements Identifiable {

    private final Long id;

    protected Entite(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("L'id ne doit pas être null");
        }
        this.id = id;
    }

    @Override
    public final Long getId() {
        return this.id;
    }

    public abstract String afficher();
}
