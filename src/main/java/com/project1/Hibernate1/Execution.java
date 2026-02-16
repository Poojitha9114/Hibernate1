package com.project1.Hibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Execution {

	public static void main(String[] args) {
		
		Product p=new Product();
		p.setpId(1001);
		p.setpName("Mobile");
		
		p.setpDescription("A-11.16GB RAM,252GB ROM");
		
		p.setpCost(29999.9f);
		
		Configuration cfg=new Configuration();
		cfg.configure("\\com\\project1\\Hibernate1\\hibernate.cfg.xml");
		cfg.addAnnotatedClass(Product.class);
		SessionFactory sf=cfg.buildSessionFactory();
		
		Session ses=sf.openSession();
		
//		Product p2=ses.get(Product.class, 1001);
//		System.out.println(p2.getpId());
//		System.out.println(p2.getpName());
//		System.out.println(p2.getpDescription());
//		System.out.println(p2.getpCost());
		
		Product p2=ses.load(Product.class, 1001);
		System.out.println(p2.getpId());
		System.out.println(p2.getpName());
		System.out.println(p2.getpDescription());
		System.out.println(p2.getpCost());
		
		
//		Transaction tx= ses.beginTransaction();
//		//ses.save(p); //Save -> Insert or update query
//		ses.persist(p);
//		//ses.saveOrUpdate(p);
//		//ses.delete(p);
//		tx.commit();
		ses.clear();
		sf.close();

	}

}
