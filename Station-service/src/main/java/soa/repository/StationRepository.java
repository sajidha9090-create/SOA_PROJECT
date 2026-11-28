package soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import soa.entity.Station;

@Repository
public interface StationRepository extends JpaRepository<Station, Long> {

}