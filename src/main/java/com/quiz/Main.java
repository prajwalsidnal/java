package com.quiz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setsName("Abhi L"); // Change values every time when you Run
        s1.setRollNo(4);
        s1.setsAge(21);



        Configuration cfg = new Configuration();   // it loads settings such as: 1.  database connection details (username, password, URL) 2.SQL dialect (MySQL, PostgreSQL, etc.) and 3.mapping information (which Java classes are linked to which tables)
        cfg.addAnnotatedClass(com.quiz.Student.class);  // this mapping is done in resource file ,  This tells Hibernate that there is an entity class named Student (in the com.quiz package)  ,The class Student should be annotated with @Entity, @Id, etc,  Hibernate uses these annotations to know which table and columns to use in the database.
        cfg.configure(); //This loads the Hibernate configuration file — usually named hibernate.cfg.xml

        SessionFactory sf = cfg.buildSessionFactory();  // created only once, It holds metadata and connection information to the database.
        Session session = sf.openSession();  // it creates single connection, You use it to perform operations like save, update, delete, query, etc.
//        Transaction transaction = session.beginTransaction(); //A transaction ensures that all operations - You can now perform operations like save(), update(), or delete() except read() — if something fails, you can roll it back.
//
//        session.persist(s1);  // saves obects into database
//        transaction.commit();  //it permanently save the data in database

        Student s2= session.find(Student.class, 62);  // this is for fetching the data from database, for this not required of transaction, persist, and commit.

        session.close();
        sf.close();


        System.out.println(s2);
    }
}