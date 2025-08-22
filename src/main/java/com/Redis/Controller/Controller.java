package com.Redis.Controller;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Redis.Dao.UserDao;
import com.Redis.Model.User;

import io.netty.channel.VoidChannelPromise;

@RestController
@RequestMapping("/user")
public class Controller {

	@Autowired
	UserDao userDao;

	@PostMapping("/save")
	public User createUser(@RequestBody User user) {
		user.setUserId(UUID.randomUUID().toString());
		return userDao.save(user);
	}

	@GetMapping("/{id}")
	public User save(@PathVariable("id") String userId) {
		return userDao.getuser(userId);
	}

	@GetMapping()
	public List<User> getAll() {
		Map<Object, Object> mp = userDao.getAllUser();
		Collection<Object> obj = mp.values();
		return obj.stream().map(value -> (User) value).collect(Collectors.toList());
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable("id") String id) {
		userDao.delete(id);
	}

}
