package com.Redis.Dao;

import java.security.PublicKey;
import java.util.Map;

import org.apache.catalina.authenticator.SavedRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import com.Redis.Model.User;

import io.lettuce.core.dynamic.annotation.Key;

@Repository
public class UserDao {

	@Autowired
	RedisTemplate< String , Object> redisTemplate ;
	
	public  static final String Key = "UserIns";
		
	public User save(User user) {
		redisTemplate.opsForHash().put(Key, user.getUserId(), user);
		return user;
	}
	
	public User getuser(String id) {
		return (User) redisTemplate.opsForHash().get(Key, id);
	}
	
	public Map<Object, Object> getAllUser() {
		return  redisTemplate.opsForHash().entries(Key);
	}
	
	public void delete(String id) {
		 redisTemplate.opsForHash().delete(Key , id);
	}
	
	
}
