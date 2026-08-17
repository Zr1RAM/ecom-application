package com.app.ecom.respository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository; // be aware of as it could be found in projects
import org.springframework.stereotype.Repository;

import com.app.ecom.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    // Additional query methods can be defined here if needed

}
