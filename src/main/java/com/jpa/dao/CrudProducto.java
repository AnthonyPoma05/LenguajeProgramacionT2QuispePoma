package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IEProducto;
import com.jpa.modelo.tbl_productoT2;

public class CrudProducto implements IEProducto {
	
	public void registrarProducto(tbl_productoT2 tblproducto) {
		EntityManagerFactory conex= Persistence.createEntityManagerFactory("T2QuispePoma");
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		em.persist(tblproducto);
		em.getTransaction().commit();
		em.close();
		
	}

	public void actualizarProducto(tbl_productoT2 tblproducto) {
		EntityManagerFactory conex= Persistence.createEntityManagerFactory("T2QuispePoma");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();

		em.merge(tblproducto);

		em.getTransaction().commit();

		em.close();
		
		
	}

	public void eliminarProducto(tbl_productoT2 tblproducto) {
		
				EntityManagerFactory  conex=Persistence.createEntityManagerFactory("T2QuispePoma");
		
				EntityManager em=conex.createEntityManager();
				
				   
				em.getTransaction().begin();
				
				tbl_productoT2 elim=em.merge(tblproducto);
				
				em.remove(elim);
				
				em.getTransaction().commit();
			
				em.close();
		
	}

	public List<tbl_productoT2> listadoProducto() {
	
				EntityManagerFactory conex=Persistence.createEntityManagerFactory("T2QuispePoma");

				EntityManager em=conex.createEntityManager();

				em.getTransaction().begin();

				List<tbl_productoT2> listado=em.createQuery("select e from tbl_productoT2 e",tbl_productoT2.class).getResultList();
				
				em.getTransaction().commit();
				
				em.close();
				
				return listado;
	}

	public tbl_productoT2 buscarProducto(tbl_productoT2 tblproducto) {
		EntityManagerFactory conex=Persistence.createEntityManagerFactory("T2quispePoma");
		
		EntityManager em=conex.createEntityManager();
		
		em.getTransaction().begin();
		
		tbl_productoT2 buscar=em.find(tbl_productoT2.class,tblproducto.getIdProductoT2());
       
		em.getTransaction().commit();	
	
		em.close();
			
		return buscar;
	}

}
