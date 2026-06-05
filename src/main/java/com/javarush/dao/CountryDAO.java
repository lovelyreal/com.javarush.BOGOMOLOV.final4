package com.javarush.dao;

import com.javarush.domain.entity.Country;
import com.javarush.util.HQLCommands;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class CountryDAO {
    SessionFactory sessionFactory;

    public CountryDAO(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    public List<Country> getAllCountry(){
        try(Session session = sessionFactory.openSession()){
            Query query = session.createQuery(HQLCommands.getAllCountry, Country.class);
            return query.getResultList();
        }
    }
}
