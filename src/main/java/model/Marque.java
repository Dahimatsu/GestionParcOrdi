package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Marque extends Base<Marque> {
    private int id;
    private String libelle;

    @Override
    protected String getNomTable() {
        return "marque";
    }

    @Override
    protected String getNomId() {
        return "id_marque";
    }

    @Override
    protected Marque mapResultSet(ResultSet rs) throws SQLException {
        Marque marque = new Marque();

        marque.setId(rs.getInt("id_marque"));
        marque.setLibelle(rs.getString("libelle"));

        return marque;
    }

    @Override
    protected String getRequeteInsert() {
        return "INSERT INTO marque (libelle) VALUES (?)";
    }

    @Override
    protected void parametrerInsert(PreparedStatement ps, Marque objet) throws SQLException {
        ps.setString(1, objet.getLibelle());
    }

    @Override
    protected String getRequeteUpdate() {
        return "";
    }

    @Override
    protected void parametrerUpdate(PreparedStatement ps, Marque marque) throws SQLException {

    }

    public Marque() {}

    public Marque(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }


}
