package com.strategy.cargo.interfaces;

import com.strategy.cargo.dto.CargoRequest;

public interface CargoProvider {

    double calculatePrice(CargoRequest request);

    String getProviderName();

    String getEstimatedDelivery();
}
