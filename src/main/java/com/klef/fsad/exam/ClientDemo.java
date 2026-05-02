package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.*;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  SessionFactory sf=new Configuration().configure().buildSessionFactory();
  Session s=sf.openSession();

  Transaction t=s.beginTransaction();

  s.save(new Booking("John",new Date(),"Confirmed",2000));
  s.save(new Booking("Alice",new Date(),"Pending",1500));
  s.save(new Booking("Bob",new Date(),"Cancelled",1000));

  t.commit();

  s.beginTransaction();

  Query<Booking> q=s.createQuery("FROM Booking",Booking.class);
  List<Booking> list=q.getResultList();

  for(Booking b:list)
   System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus()+" "+b.getAmount());

  s.getTransaction().commit();
  s.close();
  sf.close();
 }
}