package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class BookOperations implements BookOP{
	private Scanner sc=new Scanner(System.in);
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
	
	@Override
	public void insertBook() {
		
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		BookInformation bi=new BookInformation();
		System.out.print("Enter Book Title :");
		bi.setTitle(sc.nextLine());
		System.out.print("Enter Book's Author Name :");
		bi.setAuthor(sc.nextLine());
		System.out.print("Enter Book's Price :");
		bi.setPrice(sc.nextDouble());
		
		em.persist(bi);
		System.out.println("Book Data Inserted Successfully.....");
		et.commit();
		em.close();
		
	}
	
	@Override
	public void viewAllBooks() {
		String viewAll="select book from BookInformation book";
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		Query query=em.createQuery(viewAll);
		
		List result=query.getResultList();
		
		for(Object bi : result) {
			BookInformation bi2=(BookInformation)bi;
			System.out.println(bi2.toString());
		}
		em.close();
	}
	
	@Override
	public void updatePriceUsingIDandAuthor() {
		
		String update="Update BookInformation book set book.price=?1 where book.id=?2 and book.author=?3";
		
		System.out.print("Enter Book ID :");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Book's Author Name :");
		String author=sc.nextLine();
		System.out.print("Enter new Price of the Book :");
		double price=sc.nextDouble();
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		Query query=em.createQuery(update);
		
		query.setParameter(1, price);
		query.setParameter(2, id);
		query.setParameter(3, author);
		
		int result=query.executeUpdate();
		
		if(result!=0) {
			System.out.println("Data Updated");
		}else {
			System.out.println("No Data Updated");
		}
		
		et.commit();
		em.close();
		
	}
	
	@Override
	public void deleteBookByBookID() {
		System.out.print("Enter Book ID :");
		int id=sc.nextInt();
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		BookInformation bi = em.find(BookInformation.class, id);
		if(bi!=null) {
			em.remove(bi);
			et.commit();
			System.out.println("Book Removed Successfully.....");
		}else {
			System.out.println("No such ID in DB.....");
		}
		
		em.close();
		
	}
	
	@Override
	public void displayBookByTitle() {
		
		String select="select book from BookInformation book where book.title=:ti";
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		Query query=em.createQuery(select);
		
		System.out.print("Enter Title of the Book :");
		String title=sc.nextLine();
		
		query.setParameter("ti", title);
		try {
			BookInformation bi=(BookInformation)query.getSingleResult();
			System.out.println();
			System.out.println("Book ID :"+bi.getId());
			System.out.println("Book Title :"+bi.getTitle());
			System.out.println("Book's Author :"+bi.getAuthor());
			System.out.println("Book's Price :"+bi.getPrice());
		}catch (NoResultException e) {
			System.out.println("No such Book Found......");
		}
		
		em.close();
	}
}
