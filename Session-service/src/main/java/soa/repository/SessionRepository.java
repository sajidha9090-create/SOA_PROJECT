package soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import soa.entity.Session;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {

}