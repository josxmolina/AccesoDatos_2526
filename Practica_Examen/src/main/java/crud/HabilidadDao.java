package crud;

import dao.GenericDaoImpl;
import models.Habilidad;

public class HabilidadDao extends GenericDaoImpl<Habilidad, Integer> {
    public HabilidadDao(){
        super(Habilidad.class);
    }
}
