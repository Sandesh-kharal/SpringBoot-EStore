package org.codewithsandesh.store.repository;


import org.codewithsandesh.store.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}

