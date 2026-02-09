package crud;

import dao.GenericDaoImpl;
import models.Proyecto;

public class ProyectoDao extends GenericDaoImpl<Proyecto, Integer> {
    public ProyectoDao(){
        super(Proyecto.class);
    }
}
