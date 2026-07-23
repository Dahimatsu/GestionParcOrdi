package model;

import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Ordinateur extends Base<Ordinateur> {
    private int id;
    private Modele modele;
    private int ram;
    private String processeur;
    private int stockage;

    @Override
    protected String getNomTable() {
        return "ordinateur";
    }

    @Override
    protected String getNomId() {
        return "id_ordinateur";
    }

    @Override
    protected Ordinateur mapResultSet(ResultSet rs) throws SQLException {
        Ordinateur ordinateur = new Ordinateur();

        ordinateur.setId(rs.getInt("id_ordinateur"));

        Modele modele = new Modele();
        modele.setId(rs.getInt("id_modele"));
        modele.setLibelle(rs.getString("libelle_modele"));

        Marque marque = new Marque();
        marque.setId(rs.getInt("id_marque"));
        marque.setLibelle(rs.getString("libelle_marque"));

        modele.setMarque(marque);

        ordinateur.setModele(modele);

        ordinateur.setRam(rs.getInt("ram"));
        ordinateur.setProcesseur(rs.getString("processeur"));
        ordinateur.setStockage(rs.getInt("stockage"));

        return ordinateur;
    }

    @Override
    protected String getRequeteInsert() {
        return "INSERT INTO ordinateur (id_modele, ram, processeur, stockage) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected void parametrerInsert(PreparedStatement ps, Ordinateur objet) throws SQLException {
        ps.setInt(1, objet.getModele().getId());
        ps.setInt(2, objet.getRam());
        ps.setString(3, objet.getProcesseur());
        ps.setInt(4, objet.getStockage());
    }

    @Override
    protected String getRequeteUpdate() {
        return "UPDATE ordinateur SET id_modele = ?, ram = ?, processeur = ?, stockage = ? WHERE id_ordinateur = ?";
    }

    @Override
    protected void parametrerUpdate(PreparedStatement ps, Ordinateur ordinateur) throws SQLException {
        ps.setInt(1, ordinateur.getModele().getId());
        ps.setInt(2, ordinateur.getRam());
        ps.setString(3, ordinateur.getProcesseur());
        ps.setInt(4, ordinateur.getStockage());
        ps.setInt(5, ordinateur.getId());
    }

    @Override
    public List<Ordinateur> getAll() {
        List<Ordinateur> liste = new ArrayList<>();

        String sql = "SELECT od.id_ordinateur, od.ram, od.processeur, od.stockage, md.id_modele, md.libelle AS libelle_modele, mq.id_marque, mq.libelle AS libelle_marque " +
                "FROM ordinateur od " +
                "JOIN modele md ON od.id_modele = md.id_modele " +
                "JOIN marque mq ON md.id_marque = mq.id_marque " +
                "ORDER BY id_ordinateur ASC";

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

    @Override
    public Ordinateur getById(int id) {
        Ordinateur ordinateur = null;

        String sql = "SELECT od.id_ordinateur, od.ram, od.processeur, od.stockage, md.id_modele, md.libelle AS libelle_modele, mq.id_marque, mq.libelle AS libelle_marque " +
                "FROM ordinateur od " +
                "JOIN modele md ON od.id_modele = md.id_modele " +
                "JOIN marque mq ON md.id_marque = mq.id_marque " +
                "WHERE od.id_ordinateur = ?;";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                ordinateur = mapResultSet(rs);
            }
            
            rs.close();

        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération de l'ID = " + id + "  dans la table " + getNomTable());
            e.printStackTrace();
        }

        return ordinateur;
    }

    public Ordinateur() {
    }

    public Ordinateur(int id, Modele modele, int ram, String processeur, int stockage) {
        this.id = id;
        this.modele = modele;
        this.ram = ram;
        this.processeur = processeur;
        this.stockage = stockage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Modele getModele() {
        return modele;
    }

    public void setModele(Modele modele) {
        this.modele = modele;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getProcesseur() {
        return processeur;
    }

    public void setProcesseur(String processeur) {
        this.processeur = processeur;
    }

    public int getStockage() {
        return stockage;
    }

    public void setStockage(int stockage) {
        this.stockage = stockage;
    }
}
