package com.devsuperior.componente.services;

import org.springframework.stereotype.Service;

@Service
public interface GeralTaxService {

    public double  tax(double amount);
}
