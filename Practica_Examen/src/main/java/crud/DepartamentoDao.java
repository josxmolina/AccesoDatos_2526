package crud;

import dao.GenericDaoImpl;
import models.Departamento;

public class DepartamentoDao extends GenericDaoImpl<Departamento, Integer> {
    public DepartamentoDao(){
        super(Departamento.class);
    }
}
