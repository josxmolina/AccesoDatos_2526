package main;
import models.*;
import org.hibernate.Session;
import org.hibernate.query.Query;
import utils.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSession();

        System.out.println("---Consulta 1---");
        String hql = """
        from Desarrollador d
        where d.rol = 'Backend'
        """;
        Query query = session.createQuery(hql,Desarrollador.class);
        List<Object[]> resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }


        System.out.println("\n\n---Consulta 2---");
        hql = """
        from Proyecto p
        where p.presupuesto > 40000
        """;
        query = session.createQuery(hql,Proyecto.class);
        resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }

        System.out.println("\n\n---Consulta 3---");
        hql = """
        select d.nombre, p.nombre
        from Desarrollador d
        join d.proyecto p
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("Dev_nombre " + result[0]);
            System.out.println("proy_nombre " + result[1]);
            System.out.println();
        }

        System.out.println("---Consulta 4---");
        hql = """
        from Desarrollador d
        where d.proyecto.id = 2
        """;
        query = session.createQuery(hql,Desarrollador.class);
        resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }

        System.out.println("---Consulta 5---");
        hql = """
        from Desarrollador d
        where d.proyecto.id is null
        """;
        query = session.createQuery(hql,Desarrollador.class);
        resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }

        System.out.println("---Consulta 6---");
        hql = """
        select count(d)
        from Desarrollador d
        join d.proyecto p 
        where p.nombre = 'App Movil Bancaria'
        """;
        query = session.createQuery(hql,Long.class);
        resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println("total_devs " + resultados.get(i));
        }

        System.out.println("---Consulta 7---");
        hql = """
        from Proyecto p
        where p.fechaInicio < :date
        """;
        Query<Object[]> varquery = session.createQuery(hql, Object[].class);
        varquery.setParameter("date", LocalDate.of(2023,05,01));
        resultados = varquery.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }

        System.out.println("---Consulta 8---");
        hql = """
        select p.nombre, d.nombre
        from Proyecto p
        join p.desarrolladores d
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("proyecto " + result[0]);
            System.out.println("desarrollador " + result[1]);
            System.out.println();
        }


        System.out.println("---Consulta 9---");
        hql = """
        select p.nombre, sum(d.sueldo)
        from Proyecto p
        join p.desarrolladores d
        group by p.id, p.nombre
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("proyecto " + result[0]);
            System.out.println("total_salarios " + result[1]);
            System.out.println();
        }


        System.out.println("---Consulta 10---");
        hql = """
        select p.nombre, p.presupuesto, sum(d.sueldo)
        from Proyecto p
        join p.desarrolladores d
        group by p.id, p.nombre, p.presupuesto
        having sum(d.sueldo) > p.presupuesto
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("proyecto " + result[0]);
            System.out.println("presupuesto " + result[1]);
            System.out.println("total_salarios " + result[2]);
            System.out.println();
        }

        System.out.println("---Consulta 11---");
        hql = """
        from Desarrollador d
        where d.sueldo > (select avg(l.sueldo) from Desarrollador l)
        """;
        query = session.createQuery(hql,Desarrollador.class);
        resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }

        System.out.println("---Consulta 12---");
        hql = """
        select d.nombre, d.rol, p.nombre, p.presupuesto
        from Desarrollador d
        join d.proyecto p
        where d.rol = 'Backend'
        and p.fechaInicio >= :fecha
        and p.presupuesto > 1000000
        """;
        varquery = session.createQuery(hql,Object[].class);
        varquery.setParameter("fecha",LocalDate.of(2023,01,01));
        resultados = varquery.getResultList();

        for(Object[] result : resultados){
            System.out.println("Nombre " + result[0]);
            System.out.println("Rol " + result[1]);
            System.out.println("Proyecto " + result[2]);
            System.out.println("Presupuesto " + result[3]);
            System.out.println();
        }


        System.out.println("---Consulta 13---");
        hql = """
        select d.nombre, dep.nombre
        from Desarrollador d
        join d.proyecto p
        join p.departamento dep
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("Dev " + result[0]);
            System.out.println("Departamento " + result[1]);
            System.out.println();
        }

        System.out.println("---Consulta 14---");
        hql = """
        from Desarrollador d
        join d.proyecto p
        join p.departamento dep
        where dep.nombre = 'Innovación'
        """;
        query = session.createQuery(hql,Desarrollador.class);
        resultados = query.getResultList();
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(resultados.get(i));
        }

        System.out.println("---Consulta 15---");
        hql = """
        select d.nombre
        from Desarrollador d
        join d.desarrolladorHabilidades dh
        join dh.habilidad h
        where h.nombre = 'Java'
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("Dev " + result[0]);
            System.out.println();
        }

        System.out.println("---Consulta 16---");
        hql = """
        select d.nombre, count(h.id)
        from Desarrollador d
        left join d.desarrolladorHabilidades dh
        left join dh.habilidad h
        group by d.id, d.nombre
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("Nombre " + result[0]);
            System.out.println("Total_skills " + result[1]);
            System.out.println();
        }

        System.out.println("---Consulta 17---");
        hql = """
        select d.nombre, o.marcas
        from Desarrollador d
        left join d.ordenador o
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("Dev " + result[0]);
            System.out.println("Marca " + result[1]);
            System.out.println();
        }

        System.out.println("---Consulta 17---");
        hql = """
        select d.nombre, p.nombre, dep.nombre, o.modelo, h.nombre
        from Desarrollador d
        join d.proyecto p
        join p.departamento dep
        join d.ordenador o
        join d.desarrolladorHabilidades dh
        join dh.habilidad h
        where o.marcas = 'Apple'
        """;
        query = session.createQuery(hql,Object[].class);
        resultados = query.getResultList();
        for(Object[] result : resultados){
            System.out.println("nombre " + result[0]);
            System.out.println("proy " + result[1]);
            System.out.println("dept " + result[2]);
            System.out.println("modelo " + result[3]);
            System.out.println("skill " + result[4]);
            System.out.println();
        }
    }
}
