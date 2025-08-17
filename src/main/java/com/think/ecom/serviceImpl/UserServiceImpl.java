package com.think.ecom.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.think.ecom.entity.User;
import com.think.ecom.repository.UserRepository;
import com.think.ecom.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;

	@Override
	public User saveUser(User user) {
		return userRepo.saveAndFlush(user);
	}

	@Override
	public User updateUser(User user) {
		return userRepo.saveAndFlush(user);
	}

}
