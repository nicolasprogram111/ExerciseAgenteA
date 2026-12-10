package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import co.edu.sena.exerciseagentea.persistence.FatteningLotFacade;
import java.math.BigDecimal;
import java.util.List;

/**
 * Fecha: 3/12/2026
  @author Nicolas Medina
 * Objetivo: Controller levante
 */
public class FatteningLotController implements IFatteningLotController
{
    private final FatteningLotFacade fatteningLotFacade = new FatteningLotFacade();

    // Validaciones comunes para insert y update
    private void validate(FatteningLot fatteningLot) throws Exception
    {
        if (fatteningLot == null)
        {
            throw new Exception("El lote de engorde esta vacio");
        }
        if (fatteningLot.getLotCode() == null || fatteningLot.getLotCode().trim().isEmpty())
        {
            throw new Exception("El codigo de lote es obligatorio");
        }
        if (fatteningLot.getBirthdate() == null)
        {
            throw new Exception("La fecha es obligatoria");
        }
        if (fatteningLot.getDensity() <= 0)
        {
            throw new Exception("La densidad debe ser mayor a 0");
        }
        if (fatteningLot.getInitialNumber() <= 0)
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        if (fatteningLot.getFinalNumber() <= 0)
        {
            throw new Exception("El numero final es obligatorio");
        }
        if (fatteningLot.getInitialWeight() == null
                || fatteningLot.getInitialWeight().compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new Exception("El peso inicial es obligatorio");
        }
        if (fatteningLot.getLineId() == null)
        {
            throw new Exception("La linea es obligatoria");
        }
        if (fatteningLot.getShedId() == null)
        {
            throw new Exception("El galpon es obligatorio");
        }
    }

    @Override
    public void insert(FatteningLot fatteningLot) throws Exception
    {
        validate(fatteningLot);
        fatteningLotFacade.create(fatteningLot);
    }

    @Override
    public void update(FatteningLot fatteningLot) throws Exception
    {
        validate(fatteningLot);

        if (fatteningLot.getId() == null)
        {
            throw new Exception("El id es obligatorio");
        }

        // verificar existencia del lote a actualizar
        FatteningLot fatteningLotExist = find(fatteningLot.getId());
        if (fatteningLotExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }

        fatteningLotFacade.edit(fatteningLot);
    }

    @Override
    public void delete(int id) throws Exception
    {
        // verificar existencia del lote a eliminar (find ya valida el id)
        FatteningLot fatteningLotExist = find(id);
        if (fatteningLotExist == null)
        {
            throw new Exception("No existe el registro a eliminar");
        }

        fatteningLotFacade.remove(fatteningLotExist);
    }

    @Override
    public FatteningLot find(int id) throws Exception
    {
        if (id <= 0)
        {
            throw new Exception("El id es obligatorio");
        }

        return fatteningLotFacade.find(id);
    }

    @Override
    public List<FatteningLot> findAll() throws Exception
    {
        return fatteningLotFacade.findAll();
    }
}