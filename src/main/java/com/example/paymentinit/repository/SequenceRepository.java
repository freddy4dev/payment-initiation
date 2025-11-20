package com.example.paymentinit.repository;

import com.example.paymentinit.entity.SequenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SequenceRepository extends JpaRepository<SequenceEntity, String> {

    @Modifying
    @Query(value = "UPDATE sequence_generator SET seq_value = seq_value + 1 WHERE seq_name = :name", nativeQuery = true)
    void increment(@Param("name") String name);

    @Query(value = "SELECT seq_value FROM sequence_generator WHERE seq_name = :name", nativeQuery = true)
    Long getValue(@Param("name") String name);
}
