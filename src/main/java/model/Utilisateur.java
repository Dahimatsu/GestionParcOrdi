package model;

import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Utilisateur extends Base<Utilisateur> {
    private int id;
    private String nom;
    private String prenom;
    private String username;
    private String password;
    private String role;

    @Override
    protected String getNomTable() {
        return "utilisateur";
    }

    @Override
    protected String getNomId() {
        return "id_utilisateur";
    }

    @Override
    protected Utilisateur mapResultSet(ResultSet rs) throws SQLException {
        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setId(rs.getInt("id_utilisateur"));
        utilisateur.setNom(rs.getString("nom"));
        utilisateur.setPrenom(rs.getString("prenom"));
        utilisateur.setUsername(rs.getString("username"));
        utilisateur.setPassword(rs.getString("password"));
        utilisateur.setRole(rs.getString("role"));

        return utilisateur;
    }

    @Override
    protected String getRequeteInsert() {
        return "INSERT INTO Utilisateur(nom, prenom, username, password, role) VALUES(?,?,?,?,?)";
    }

    @Override
    protected void parametrerInsert(PreparedStatement ps, Utilisateur objet) throws SQLException {

    }

    @Override
    protected String getRequeteUpdate() {
        return "";
    }

    @Override
    protected void parametrerUpdate(PreparedStatement ps, Utilisateur objet) throws SQLException {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Utilisateur checkLogin(String username, String password) {
        Utilisateur utilisateur = null;

        String sql = "SELECT * FROM utilisateur " +
                "WHERE username = ? " +
                "AND password = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    utilisateur = mapResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération dans la table " + getNomTable());
            e.printStackTrace();
        }

        return utilisateur;
    }
}
