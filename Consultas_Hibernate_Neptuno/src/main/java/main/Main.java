package main;

import models.Categoria;
import models.Producto;
import org.hibernate.Session;
import org.hibernate.query.Query;
import utils.HibernateUtil;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSession();

        System.out.println("---- Primera Consulta ----");
        String hql = """
        SELECT c.categoria, p.producto
        FROM Producto p
        JOIN p.categoria c
        WHERE p.producto LIKE '%q%'
        ORDER BY c.categoria, p.producto
        """;
        Query query = session.createQuery(hql, Object[].class);
        List<Object[]> resultados = query.getResultList();
        for(Object[] fila: resultados){
            System.out.println("\nCategoria: " + fila[0]);
            System.out.println("Producto: "+fila[1]);
            System.out.println("-----");
        }

        System.out.println("\n\n---- Segunda Consulta ----");
        hql = """
        SELECT p.id, c.pais, p.fechaPedido
        FROM Pedido p
        INNER JOIN p.cliente c
        WHERE p.fechaPedido BETWEEN :startDate AND :endDate
        ORDER BY p.fechaPedido, p.id
        """;
        var varQuery = session.createQuery(hql, Object[].class);
        varQuery.setParameter("startDate", LocalDate.of(1997, 5, 1));
        varQuery.setParameter("endDate", LocalDate.of(1997, 5, 31));
        resultados = varQuery.getResultList();
        for(Object[] fila: resultados){
            System.out.println("\nNúmero pedido: "+fila[0]);
            System.out.println("Pais: "+fila[1]);
            System.out.println("Fecha Pedido: "+fila[2]);
            System.out.println("-----");
        }


        System.out.println("\n\n---- Tercera Consulta ----");
        hql = """
        SELECT d.pedido.id, p.fechaPedido, d.cantidad, s.producto, d.precioUnidad
        FROM Pedido p
        JOIN p.detalles d
        JOIN d.producto s
        WHERE p.id = 10285 OR p.id = 10298
        ORDER BY p.id, p.fechaPedido
        """;
        query = session.createQuery(hql, Object[].class);
        resultados = query.getResultList();

        for(Object[] fila: resultados){
            System.out.println("\nPedido: "+fila[0]);
            System.out.println("Fecha Pedido: "+fila[1]);
            System.out.println("Cantidad: "+fila[2]);
            System.out.println("Producto: "+fila[3]);
            System.out.println("Precio/Unidad: "+fila[4]);
            System.out.println("-----");
        }


        System.out.println("\n\n---- Cuarta Consulta ----");
        hql = """
        SELECT year(p.fechaPedido), month(p.fechaPedido), 
        sum(d.cantidad * d.precioUnidad * (1 - d.descuento))
        from Pedido p 
        inner join p.detalles d
        group by 1, 2 
        order by 3
        """;
        query = session.createQuery(hql, Object[].class);
        resultados = query.getResultList();

        for(Object[] fila: resultados){
            System.out.println("\nAño: "+fila[0]);
            System.out.println("Mes: "+fila[1]);
            System.out.println("Total: "+fila[2]);
            System.out.println("-----");
        }

        System.out.println("\n\n---- Quinta Consulta ----");
        hql = """
        FROM Pedido p WHERE p.empleado.nombre = 'Nancy'
        """;

        query = session.createQuery(hql, Object[].class);
        resultados = query.getResultList();
        for(Object[] fila: resultados){
            for (int i = 0; i < fila.length;  i++) {
                System.out.println(fila[i] + ",\n");
            }
        }

        System.out.println("\n\n---- Sexta Consulta ----");
        hql = """
        FROM Pedido p WHERE p.cliente.codigo = 'ANTON'
        """;

        query = session.createQuery(hql, Object[].class);
        resultados = query.getResultList();
        for(Object[] fila: resultados){
            for (int i = 0; i < fila.length;  i++) {
                System.out.println(fila[i] + ",\n");
            }
        }

        System.out.println("\n\n---- Septima Consulta ----");
        hql = """
        select p.categoria.categoria, count(p.id), avg(p.precioUnidad)
        from Producto p
        left join p.categoria
        group by p.categoria
        """;
        query = session.createQuery(hql, Object[].class);
        resultados = query.getResultList();

        for(Object[] fila: resultados){
            System.out.println("\nCategoria: "+fila[0]);
            System.out.println("count(id): "+fila[1]);
            System.out.println("precio_medio: "+fila[2]);
            System.out.println("-----");
        }

        System.out.println("\n\n---- Octava Consulta ----");
        hql = """
        select distinct d.pedido.id
        from Detalle d
        where d.producto.id in (Select id from Producto p where p.categoria.id in (2,3) )
        order by 1
        """;
        query = session.createQuery(hql, Object[].class);
        resultados = query.getResultList();
        for(Object[] fila: resultados){
            System.out.println("Pedido_id "+fila[0]);
        }

        System.out.println("\n\n---- Novena Consulta ----");
        hql = """
        select distinct c.empresa
        from Cliente c
        inner join c.pedidos p
        inner join p.detalles d
        inner join d.producto s
        where p.fechaPedido between :startDate and :endDate
        and d.producto.producto like '%queso%'
        """;

        varQuery = session.createQuery(hql, Object[].class);
        varQuery.setParameter("startDate", LocalDate.of(1997, 7, 1));
        varQuery.setParameter("endDate", LocalDate.of(1997, 7, 31));
        resultados = varQuery.getResultList();
        for(Object[] fila: resultados){
            System.out.println("Empresa "+fila[0]);
        }
    }
}