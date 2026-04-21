package org.codewithsandesh.store.repository;


import org.codewithsandesh.store.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Controller;

@Controller

public interface UserRepository extends JpaRepository<User, Long> {
}

