package com.javarush.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.javarush.redis.CityCountry;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisStringCommands;
import org.hibernate.SessionFactory;

import java.util.List;

public class RedisConnectionDAO {
    SessionFactory sessionFactory;

    public RedisConnectionDAO(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    public RedisClient getRedisConnection(){return prepareRedisClient();}

    private RedisClient prepareRedisClient() {
        RedisClient redisClient = RedisClient.create(RedisURI.create("localhost", 6379));
        try (StatefulRedisConnection<String, String> connection = redisClient.connect()) {
            System.out.println("\nConnected to Redis\n");
        }
        return redisClient;
    }


}
