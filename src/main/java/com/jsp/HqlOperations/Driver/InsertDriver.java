package com.jsp.HqlOperations.Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.HqlOperations.Entity.Developer;

public class InsertDriver {
	public static void main(String[] args) {
		
		  EntityManagerFactory emf =
	                Persistence.createEntityManagerFactory("pg");
	        EntityManager em = emf.createEntityManager();
	        EntityTransaction et = em.getTransaction();
	        
	        Developer d1 = new Developer(101,"Vaibhav",20000,"Male","Java");
	        Developer d2 = new Developer(102,"Ram",50000,"Male","C++");
	        Developer d3 = new Developer(103,"Anjali",60000,"Female","Python");
	        Developer d4 = new Developer(104,"Shreya",100000,"Female","SQl");
	        
	        et.begin();
	        em.persist(d1);
	        em.persist(d2);
	        em.persist(d3);
	        em.persist(d4);
	        et.commit();
	        em.close();
	        System.out.println("Data Inserted Succesfully");
	        emf.close();
	        
	        
	}

}
