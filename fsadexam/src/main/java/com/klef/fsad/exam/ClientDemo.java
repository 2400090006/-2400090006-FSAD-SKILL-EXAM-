package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		
		// INSERT RECORD
		Transaction tx1 = session.beginTransaction();
		
		Movie m = new Movie("RRR","2022","Released");
		session.save(m);
		
		tx1.commit();
		System.out.println("Record Inserted");
		
		
		// UPDATE USING HQL POSITIONAL PARAMETERS
		Transaction tx2 = session.beginTransaction();
		
		Query q = session.createQuery("update Movie set name=?1 , status=?2 where id=?3");
		
		q.setParameter(1,"Bahubali");
		q.setParameter(2,"Updated");
		q.setParameter(3,1);
		
		q.executeUpdate();
		
		tx2.commit();
		
		System.out.println("Record Updated");
		
		session.close();
		sf.close();
	}
}