/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;


import co.edu.sena.exerciseagentea.model.Fattening_lot;
import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.model.Shed;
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
            String sql = "update fattening_lot set lot_code = ?, birthdate = ?, density = ?, " + 
                         "initial_number = ?, final_number = ?, initial_weight = ?, line_id = ?, shed_id = ? where id = ?";

            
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
            String sql = "delete from Fattening_lot where id = ?";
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
            String query = "select * from fattening_lot, line, shed where fattening_lot.line_id = line.id and fattening_lot.shed_id = shed.id";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            
            while(resultSet.next())
            {
                Line line = new  Line (resultSet.getInt(10), resultSet.getString(11));
                Shed shed = new  Shed (resultSet.getInt(12), resultSet.getInt(13),resultSet.getString(14));
                
               Fattening_lot fattening_lot = new Fattening_lot();
               fattening_lot.setId(resultSet.getInt("id"));
               fattening_lot.setLot_code(resultSet.getString("lot_code"));
               fattening_lot.setBirthdate(resultSet.getString("birthdate").toString());
               fattening_lot.setDensity(resultSet.getInt("density"));
               fattening_lot.setInitial_number(resultSet.getInt("initial_number"));
               fattening_lot.setFinal_number(resultSet.getInt("final_number"));
               fattening_lot.setInitial_weight(resultSet.getDouble("initial_weight"));
               fattening_lot.setLine_id(line);
               fattening_lot.setShed_id(shed);
 
                
                result.add(fattening_lot);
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
    
    public Fattening_lot find(int id)
    {
        Fattening_lot user = null;
        try {
            connect();
            String query = "select * from fattening_lot, line, shed where fattening_lot.id = 1 and fattening_lot.line_id = line.id and fattening_lot.shed_id = shed.id";
            PreparedStatement ps = connection.prepareCall(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();
            
            if(resultSet.next())
            {
                
                //FK
                Line line = new  Line (resultSet.getInt(10), resultSet.getString(11));
                Shed shed = new  Shed (resultSet.getInt(12), resultSet.getInt(13),resultSet.getString(14));
                
                user = new Fattening_lot();
                user.setId(resultSet.getInt("id"));
                user.setLot_code(resultSet.getString("document"));
                user.setBirthdate(resultSet.getString("fullname").toString());
                user.setInitial_number(resultSet.getInt("email"));
                user.setFinal_number(resultSet.getInt("password"));
                user.setInitial_weight(resultSet.getDouble("status"));
                user.setLine_id(line);
                user.setShed_id(shed);
                               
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