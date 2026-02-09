package main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import model.*;
import utils.HibernateUtil;

public class Main {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		
		//Select básico
		System.out.println("---- SELECT BÁSICO ----\n");
		String hql = "FROM Empleado";
		Query query = session.createQuery(hql);
		List<Empleado> empleados = query.list();
		for (Empleado empleado : empleados) {
			System.out.println("\n"+empleado);
		}
		
		//Select con where
		System.out.println("\n---- SELECT CON WHERE ----\n");
		hql = "From Localidad l where l.codLocalidad = 30";
		query = session.createQuery(hql, Localidad.class);
		List<Localidad> localidades = query.list();
		for (Localidad localidad : localidades) {
			System.out.println("\nNombre: "+localidad.getNombre()+"\nCódigo: "+localidad.getCodLocalidad());			
		}
		
		System.out.println("\n---- SELECT CON JOIN ----\n");
	    hql = "Select r.nombre, l.nombre from Restaurante r inner join r.localidad l";
	    query = session.createQuery(hql, Object[].class);
		List<Object[]> resultados = query.getResultList();
		for (Object[] fila : resultados) {
		    String nombreRestaurante = (String) fila[0];
		    String nombreLocalidad = (String) fila[1];
		    System.out.println("Restaurante: " + nombreRestaurante + " - Ciudad: " + nombreLocalidad);
		}
		
	}

}
