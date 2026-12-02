/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;


import co.edu.sena.exerciseagentea.model.Fattening_lot;
import co.edu.sena.exerciseagentea.utils.MessageUtils;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



/**
 *Fecha: 25/11/26
 * @author Aprendiz
 * Objetivo:Clase para conexion a tabla line
 */

public class DBFattening_lot extends DBConnection{
    
    public void insert(Fattening_lot fattening_lot)
    {
        try {
            connect();            
            String sql = "insert into fattening_lot (lot_code,birthdate,density," + 
                         "initial_number,final_number,initial_weight, line_id, shed_id)" + " values (?,?,?,?,?,?,?,?)";
            
            PreparedStatement ps = connection.prepareStatement(sql);
            int position = 0;
            ps.setString(++position, fattening_lot.getLot_code());
            ps.setDate(++position, java.sql.Date.valueOf(fattening_lot.getBirthdate()));
            ps.setInt(++position, fattening_lot.getDensity());
            ps.setInt(++position, fattening_lot.getInitial_number());
            ps.setInt(++position, fattening_lot.getFinal_number());
            ps.setDouble(++position, fattening_lot.getInitial_weight());
            ps.setInt(++position, fattening_lot.getLine_id().getId());
            ps.setInt(++position, fattening_lot.getShed_id().getId());  
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al insertar el usuario " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public void update(Fattening_lot fattening_lot)
    {
        try {
            connect();            
            String sql = "insert into fattening_lot (lot_code,birthdate,density," + 
                         "initial_number,final_number,initial_weight, line_id, shed_id)" + " values (?,?,?,?,?,?,?,?)";
            
            PreparedStatement ps = connection.prepareStatement(sql);
            int position = 0;
            ps.setString(++position, fattening_lot.getLot_code());
            ps.setDate(++position, java.sql.Date.valueOf(fattening_lot.getBirthdate()));
            ps.setInt(++position, fattening_lot.getDensity());
            ps.setInt(++position, fattening_lot.getInitial_number());
            ps.setInt(++position, fattening_lot.getFinal_number());
            ps.setDouble(++position, fattening_lot.getInitial_weight());
            ps.setInt(++position, fattening_lot.getLine_id().getId());
            ps.setInt(++position, fattening_lot.getShed_id().getId());  
            ps.executeUpdate();
            ps.close();              
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al modificar el usuario " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public void delete(int id)
    {
        try {
            connect();            
            String sql = "delete from user where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);            
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al eliminar la línea " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public List<Fattening_lot> findAll()
    {
        List<Fattening_lot> result = new ArrayList<>();
        try {
            connect();
            String query = "select * from fattening_lot, line where fattening_lot.line_id = line.id and shed where fattening_lot.shed_id = shed.id ";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            
            while(resultSet.next())
            {
                Line line = new Line(resultSet.getInt(8), resultSet.getString("name"));
                
                Line line = new Line();
                line.setId(resultSet.getInt("id"));
                line.setDocument(resultSet.getLong("document"));
                line.setFullname(resultSet.getString("fullname"));
                line.setEmail(resultSet.getString("email"));
                line.setPassword(resultSet.getString("password"));
                line.setStatus(resultSet.getString("status"));
                line.setRole(line);
                result.add(Fattening_lot);
            }
            
            resultSet.close();
            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar el usuario " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return result;
    }
    
    public User find(int id)
    {
        User user = null;
        try {
            connect();
            String query = "select * from user, role where user.id = ? and user.role_id = role.id";
            PreparedStatement ps = connection.prepareCall(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();
            
            if(resultSet.next())
            {
                
                //FK
                Role role = new Role(resultSet.getInt(8), resultSet.getString("name"));
                
                user = new User();
                user.setId(resultSet.getInt("id"));
                user.setDocument(resultSet.getLong("document"));
                user.setFullname(resultSet.getString("fullname"));
                user.setEmail(resultSet.getString("email"));
                user.setPassword(resultSet.getString("password"));
                user.setStatus(resultSet.getString("status"));
                user.setRole(role);
                               
            }
            
            resultSet.close();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar las líneas " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return user;
    }
    
    
    
}