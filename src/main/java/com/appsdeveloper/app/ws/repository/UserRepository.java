package com.appsdeveloper.app.ws.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.appsdeveloper.app.ws.entity.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {

	static Object findbyEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
}
