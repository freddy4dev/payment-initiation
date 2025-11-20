package com.example.paymentinit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "sequence_generator")
@Getter
@Setter
public class SequenceEntity {

    @Id
    private String seqName;

    private Long seqValue;

}
