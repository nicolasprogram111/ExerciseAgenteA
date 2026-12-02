/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.db.DBFattening_lot;
import co.edu.sena.exerciseagentea.model.Fattening_lot;
import java.util.List;

/**
 *
 * @author nicol
 */

    public class Fattening_lotController implements IFattening_lotController {
    private final DBFattening_lot dbFattening_lot = new DBFattening_lot();
   

    @Override
    public void insert(Fattening_lot fattening_lot) throws Exception {
        if(fattening_lot == null)
        {
            throw new Exception("El usuario esta vacio");
        }
        
        if("".equals(fattening_lot.getLot_code()))
        {
            throw new Exception("El codigo de lote es obligatorio");
        }
        if("".equals(fattening_lot.getBirthdate()))
        {
            throw new Exception("La fecha es obligatorio");
        }
        if(fattening_lot.getDensity() == 0)
        {
            throw new Exception("La densidad no puede ser igual menor o igual a 0 ");
        }
        if(fattening_lot.getInitial_number() == 0)
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        
       if(fattening_lot.getFinal_number() == 0)
        {
            throw new Exception("El numero final es obligatorio");
        }
       if(fattening_lot.getInitial_weight() == 0)
        {
            throw new Exception("La altura inicial es obligatorio");
        }
       if(fattening_lot.getLine_id() == null)
        {
            throw new Exception("La linea es obligatoria");
        }     
        if(fattening_lot.getShed_id() == null)
        {
            throw new Exception("El galpon es obligatorio");
        }  
        dbFattening_lot.insert(fattening_lot);
    }

    @Override
    public void update(Fattening_lot fattening_lot) throws Exception {
        if(fattening_lot == null)
        {
            throw new Exception("El usuario esta vacio");
        }
        
        if("".equals(fattening_lot.getLot_code()))
        {
            throw new Exception("El codigo de lote es obligatorio");
        }
        if("".equals(fattening_lot.getBirthdate()))
        {
            throw new Exception("La fecha es obligatorio");
        }
        if(fattening_lot.getDensity() == 0)
        {
            throw new Exception("La densidad no puede ser igual menor o igual a 0 ");
        }
        if(fattening_lot.getInitial_number() == 0)
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        
       if(fattening_lot.getFinal_number() == 0)
        {
            throw new Exception("El numero final es obligatorio");
        }
       if(fattening_lot.getInitial_weight() == 0)
        {
            throw new Exception("El peso inicial es obligatorio");
        }
       if(fattening_lot.getLine_id() == null)
        {
            throw new Exception("La linea es obligatoria");
        }     
        if(fattening_lot.getShed_id() == null)
        {
            throw new Exception("El galpon es obligatorio");
        } 
        
        //verificar existencia de la linea a actualizar
        Fattening_lot fattening_lotExist = find(fattening_lot.getId());
        if(fattening_lotExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        dbFattening_lot.update(fattening_lot);
    }

    @Override
    public void delete(int id) throws Exception {
    if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        //verificar existencia de la linea a eliminar
        Fattening_lot fattening_lotExist = find(id);
        if(fattening_lotExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        dbFattening_lot.delete(id);    }

    @Override
    public Fattening_lot find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return dbFattening_lot.find(id);   
    }

    @Override
    public List<Fattening_lot> findAll() throws Exception {
        return dbFattening_lot.findAll();
    }
    
    
    
}
  
