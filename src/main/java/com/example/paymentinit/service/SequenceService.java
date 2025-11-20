package com.example.paymentinit.service;

import com.example.paymentinit.repository.SequenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SequenceService {

    @Autowired
    private SequenceRepository repo;

    @Transactional
    public Long nextVal(String name) {
        repo.increment(name);
        return repo.getValue(name);
    }
}
