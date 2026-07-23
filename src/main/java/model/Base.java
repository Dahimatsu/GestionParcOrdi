package model;

import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public abstract class Base<Type>
{
    protected abstract String getNomTable();
    protected abstract String getNomId();
    protected abstract Type mapResultSet(ResultSet rs) throws SQLException;

    protected abstract String getRequeteInsert();
    protected abstract void parametrerInsert(PreparedStatement ps, Type objet) throws SQLException;

    protected abstract String getRequeteUpdate();
    protected abstract void parametrerUpdate(PreparedStatement ps, Type objet) throws SQLException;


    public boolean insert(Type objet) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(getRequeteInsert())) {

            parametrerInsert(ps, objet);

            int lignesModifiees = ps.executeUpdate();
            return lignesModifiees > 0;

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion dans la table " + getNomTable());
            e.printStackTrace();
            
            throw new RuntimeException("Echec de l'insertion dans " + getNomTable() + " : " + e.getMessage(), e);
        }
    }

    public List<Type> getAll() {
        List<Type> liste = new ArrayList<>();
        String sql = "SELECT * FROM " + getNomTable() ;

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

    public Type getById(int id) {
        Type objet = null;

        String sql = "SELECT * FROM " + getNomTable() + " WHERE " + getNomId() + " = ?";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                objet = mapResultSet(rs);
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération de l'ID dans la table " + getNomTable());
            e.printStackTrace();
        }

        return objet;
    }

    public boolean update(Type objet) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(getRequeteUpdate())) {

            parametrerUpdate(ps, objet);

            int lignesModifiees = ps.executeUpdate();
            return lignesModifiees > 0;

        } catch (SQLException e) {
            System.err.println("Erreur lors de la modification dans la table " + getNomTable());
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM " + getNomTable() + " WHERE " + getNomId() + " = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);

            int lignesModifiees = ps.executeUpdate();
            return lignesModifiees > 0;

        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression de l'ID " + id + " dans " + getNomTable());
            e.printStackTrace();
            return false;
        }
    }
}
