package com.silasadinoyi.workflow_automation.repository;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface RelationshipManagerRepository extends JpaRepository<RelationshipManager, Long> {
    RelationshipManager findByEmailAndPassword(String email, String password);

    RelationshipManager findByEmail(String email);

    @Query("SELECT MAX(r.rmCode) FROM RelationshipManager r")
    String findMaxRmCode();

    Optional<RelationshipManager> findByRmCode(String rmCode);
}
