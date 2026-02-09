package crud;

import dao.GenericDaoImpl;
import models.Ordenador;

public class OrdenadorDao extends GenericDaoImpl<Ordenador, Integer> {
    public OrdenadorDao(){
        super(Ordenador.class);
    }
}
