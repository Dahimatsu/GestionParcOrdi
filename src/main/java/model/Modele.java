package model;

import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Modele extends Base<Modele> {
    private int id;
    private String libelle;
    private Marque marque;
    private String reference;

    @Override
    protected String getNomTable() {
        return "modele";
    }

    @Override
    protected String getNomId() {
        return "id_modele";
    }

    @Override
    protected Modele mapResultSet(ResultSet rs) throws SQLException {
        Modele modele = new Modele();

        modele.setId(rs.getInt("id_modele"));
        modele.setLibelle(rs.getString("libelle_modele"));

        Marque marque = new Marque();
        marque.setId(rs.getInt("id_marque"));
        marque.setLibelle(rs.getString("libelle_marque"));
        modele.setMarque(marque);

        modele.setReference(rs.getString("reference"));

        return modele;
    }

    @Override
    protected String getRequeteInsert() {
        return "INSERT INTO modele (libelle, id_marque, reference) VALUES (?, ?, ?)";
    }

    @Override
    protected void parametrerInsert(PreparedStatement ps, Modele objet) throws SQLException {
        ps.setString(1, objet.getLibelle());
        ps.setInt(2, objet.getMarque().getId());
        ps.setString(3, objet.getReference());
    }

    @Override
    protected String getRequeteUpdate() {
        return "";
    }

    @Override
    protected void parametrerUpdate(PreparedStatement ps, Modele objet) throws SQLException {

    }

    @Override
    public List<Modele> getAll() {
        List<Modele> liste = new ArrayList<>();

        String sql = "SELECT md.id_modele, md.libelle AS libelle_modele, mq.id_marque, mq.libelle AS libelle_marque, md.reference " +
                     "FROM modele md " +
                     "JOIN marque mq ON md.id_marque = mq.id_marque";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des données de la table " + getNomTable());
            e.printStackTrace();
        }

        return liste;
    }

    public Modele() {
    }

    public Modele(int id, String libelle, Marque marque, String reference) {
        this.id = id;
        this.libelle = libelle;
        this.marque = marque;
        this.reference = reference;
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

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}
