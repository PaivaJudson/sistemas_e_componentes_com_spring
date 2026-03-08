package com.devsuperior.componente.services;

import org.springframework.stereotype.Service;

@Service
public class TaxService implements GeralTaxService{

    @Override
    public double  tax(double amount){
        return amount * 0.2;
    }

}
