package model;

import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdinateurEtat extends Base<OrdinateurEtat>{
    private int id;
    private int idOrdinateur;
    private int etat;
    private Date date;
    private int observation;

    @Override
    protected String getNomTable() {
        return "etat_ordinateur";
    }

    @Override
    protected String getNomId() {
        return "id_etat_ordinateur";
    }

    @Override
    protected OrdinateurEtat mapResultSet(ResultSet rs) throws SQLException {
        return null;
    }

    @Override
    protected String getRequeteInsert() {
        return "INSERT INTO etat_ordinateur (id_ordinateur, id_etat, date_etat, id_observation) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected void parametrerInsert(PreparedStatement ps, OrdinateurEtat objet) throws SQLException {
        ps.setInt(1, objet.getIdOrdinateur());
        ps.setInt(2, objet.getEtat());
        ps.setDate(3, objet.getDate());
        ps.setInt(4, objet.getObservation());
    }

    @Override
    protected String getRequeteUpdate() {
        return "";
    }

    @Override
    protected void parametrerUpdate(PreparedStatement ps, OrdinateurEtat objet) throws SQLException {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdOrdinateur() {
        return idOrdinateur;
    }

    public void setIdOrdinateur(int id_ordinateur) {
        this.idOrdinateur = id_ordinateur;
    }

    public int getEtat() {
        return etat;
    }

    public void setEtat(int etat) {
        this.etat = etat;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getObservation() {
        return observation;
    }

    public void setObservation(int observation) {
        this.observation = observation;
    }

    public int getNbOrdiDate(Date dateEtat, int etat) {
        int nbOrdi = 0;

        String sql = "SELECT COUNT(*) AS nb_ordi " +
                "FROM ( " +
                "    SELECT DISTINCT ON (id_ordinateur) id_ordinateur, id_etat " +
                "    FROM " + getNomTable() + " " +
                "    WHERE date_etat = ? " +
                "    ORDER BY id_ordinateur, date_etat DESC, id_etat_ordinateur DESC " +
                ") dernier_etat " +
                "WHERE id_etat = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, dateEtat);
            ps.setInt(2, etat);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nbOrdi = rs.getInt("nb_ordi");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des données de la table " + getNomTable());
            e.printStackTrace();
        }

        return nbOrdi;
    }

    public int getNbOrdiParObs(Date dateEtat, int idObservation) {
        int nbOrdi = 0;

        String sql = "SELECT COUNT(*) AS nb_ordi " +
                "FROM ( " +
                "    SELECT DISTINCT ON (id_ordinateur) id_ordinateur, id_etat, id_observation " +
                "    FROM " + getNomTable() + " " +
                "    WHERE date_etat = ? " +
                "    ORDER BY id_ordinateur, date_etat DESC, id_etat_ordinateur DESC " +
                ") dernier_etat " +
                "WHERE id_etat = ? " +
                "AND id_observation = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, dateEtat);
            ps.setInt(2, 2);
            ps.setInt(3, idObservation);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nbOrdi = rs.getInt("nb_ordi");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des données de la table " + getNomTable());
            e.printStackTrace();
        }

        return nbOrdi;
    }

}
