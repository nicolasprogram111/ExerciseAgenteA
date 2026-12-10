package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

/**
 * Objetivo: Interface del controller de lote de engorde
 * @author Nicolas Medina
 */
public interface IFatteningLotController
{
    public void insert(FatteningLot fatteningLot) throws Exception;
    public void update(FatteningLot fatteningLot) throws Exception;
    public void delete(int id) throws Exception;
    public FatteningLot find(int id) throws Exception;
    public List<FatteningLot> findAll() throws Exception;
}