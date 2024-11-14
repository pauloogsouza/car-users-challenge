package com.challenge.core.repository;

import com.challenge.core.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u JOIN u.cars c GROUP BY u ORDER BY SUM(c.uses) DESC, u.login ASC")
    List<User> findAllOrdered();

    Optional<User> findByLogin(String login);

    @Query("UPDATE User u SET u.lastLogin = current_timestamp WHERE u.id = ?1")
    @Modifying
    void updateLastLogin(Long id);

    boolean existsByLoginIgnoreCase(String login);

    boolean existsByEmailIgnoreCase(String email);
}
