package com.javarush.util;

public interface HQLCommands {
    String getAllCountry = "select c from Country c join fetch c.languages";
    String getAllCity = "from City";
    String cityCount = "select count(c) from City c";
    String getCityById = "select c from City c join fetch c.country where c.id = :ID";
}
