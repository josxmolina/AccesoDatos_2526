package crud;

import dao.GenericDaoImpl;
import models.DesarrolladorHabilidad;

public class DesarrolladorHabilidadDao extends GenericDaoImpl<DesarrolladorHabilidad, Integer> {
    public DesarrolladorHabilidadDao(){
        super(DesarrolladorHabilidad.class);
    }
}
