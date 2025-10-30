package com.thinh.demo.repository;

import com.thinh.demo.entity.InvalidatedToken;
import com.thinh.demo.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken, String> {
}
