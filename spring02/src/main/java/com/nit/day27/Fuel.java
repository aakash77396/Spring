package com.nit.day27;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
//@Component
public class Fuel {
	private String fuelType;
    private double fuelQuantity;
}
