package com.example.currency.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.currency.model.ConversionHistory;

public interface ConversionRepository extends JpaRepository<ConversionHistory, Long> {


    
}
