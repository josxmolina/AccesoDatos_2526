package crud;

import dao.GenericDaoImpl;
import models.Desarrollador;

public class DesarrolladorDao extends GenericDaoImpl<Desarrollador, Integer> {
    public DesarrolladorDao(){
        super(Desarrollador.class);
    }
}
