package com.javarush.dao;

import com.javarush.domain.entity.City;
import com.javarush.util.HQLCommands;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class CityDAO {
    SessionFactory sessionFactory;

    public CityDAO(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    public List<City> getCityByOffset(int offset,  int limit){
        try(Session session = sessionFactory.openSession()){
            Query totalCities = session.createQuery(HQLCommands.getAllCity, City.class);
            totalCities.setFirstResult(offset);
            totalCities.setMaxResults(limit);
            return totalCities.getResultList();
        }
    }
    public int getTotalAmountOfCity(){
        try(Session session = sessionFactory.openSession()){
            Query query = session.createQuery(HQLCommands.cityCount, Long.class);
            return Math.toIntExact((Long) query.getSingleResult());
        }
    }
    public City getById(Integer id) {
        Query query = sessionFactory.getCurrentSession().createQuery(HQLCommands.getCityById, City.class);
        query.setParameter("ID", id);
        return (City) query.getSingleResult();
    }
}
